package pokemon;

import java.util.Random;

/**
 * Le istanze di questa classe sono le mosse dei pokemon.
 * Memorizza informazioni sul nome, tipo, categoria, statistiche che puo'
 * modificare durante l'attacco e la sua potenza base.
 * Fornisce anche metodi per calcolare l'efficacia della mossa contro
 * un Pokemon e per eseguire l'attacco stesso.
 * @author Francesco
 */
public class Mossa {
	//campi
	private EnumMosse nomeMossa;
	private EnumTipi tipoMossa;
	private EnumCategoriaMossa categoria;
	private int potenza;
	private EnumStats[] statsAtk;
	private EnumStats[] statsDef;
	private MapTipi mapTipi = new MapTipi();
	
	
	//costruttori
	
    /**
     * Crea un oggetto Mossa con il nome specificato.
     * Recupera tipo, categoria e potenza dall'oggetto EnumMosse fornito.
     * Questo costruttore serve per creare una mossa della categoria Fisica o Speciale.
     * @param nomeMossa Il nome della mossa.
     */
	public Mossa(EnumMosse nomeMossa) {
		this.nomeMossa = nomeMossa;
		this.tipoMossa = nomeMossa.getTipoMossa();
		this.categoria = nomeMossa.getCategoriaMossa();
		this.potenza = nomeMossa.getPotenza();
	}
	
    /**
     * Crea un oggetto Mossa con il nome specificato, i modificatori di statistiche di attacco e i modificatori di statistiche di difesa.
     * Recupera tipo, categoria e potenza dall'oggetto EnumMosse fornito.
     * Questo costruttore serve per creare una mossa della categoria Stato.
     *
     * @param nomeMossa		Il nome della mossa.
     * @param statsAtk		Un array di statistiche che questa mossa puo' aumentare sul Pokemon attaccante.
     * @param statsDef		Un array di statistiche che questa mossa puo' diminuire sul Pokemon difensore.
     */
	public Mossa(EnumMosse nomeMossa, EnumStats[] statsAtk, EnumStats[] statsDef) {
		this.nomeMossa = nomeMossa;
		this.tipoMossa = nomeMossa.getTipoMossa();
		this.categoria = nomeMossa.getCategoriaMossa();
		this.statsAtk = statsAtk;
		this.statsDef = statsDef;
		this.potenza = nomeMossa.getPotenza();
	}
	
	
	//metodi
	
	/** @return il nome della mossa come {@link EnumMosse}*/
	public EnumMosse getNomeMossa() {
		return this.nomeMossa;
	}
	/** @return il tipo della mossa come {@link EnumTipi}*/
	public EnumTipi getTipoMossa() {
		return this.tipoMossa;
	}
	
	/** @return la categoria della mossa come {@link EnumCategoriaMossa}*/
	public EnumCategoriaMossa getCategoriaMossa() {
		return this.categoria;
	}
	
	/** @return la potenza della mossa come {@link int}*/
	public int getPotenzaMossa() {
		return this.potenza;
	}
	
    /** @return	Un array di statistiche che questa mossa puo' aumentare sul Pokemon attaccante.*/
	public EnumStats[] getStatsDaModAtk() {
		return this.statsAtk;
	}
	
    /** @return	Un array di statistiche che questa mossa puo' diminuire sul Pokemon difensore.*/
	public EnumStats[] getStatsDaModDef() {
		return this.statsDef;
	}
	
    /** @return	Un array di tipi che non hanno effetto contro il tipo di questa mossa.*/
	public EnumTipi[] getNonEff() {
		return mapTipi.getNonEff(this.tipoMossa);
	}
	
    /** @return Un array di tipi che hanno poco effetto contro il tipo di questa mossa.*/
	public EnumTipi[] getPocoEff() {
		return mapTipi.getPocoEff(this.tipoMossa);
	}
	
    /** @return Un array di tipi che sono super efficaci contro il tipo di questa mossa.*/
	public EnumTipi[] getSuperEff() {
		return mapTipi.getSuperEff(this.tipoMossa);
	}
	
    /**
     * Calcola l'efficacia di questa mossa contro un determinato Pokemon.
     *
     * @param difensore Il Pokemon contro cui si vuole calcolare l'efficacia della mossa.
     * @return Un valore double che rappresenta l'efficacia della mossa
     * (1.0 per efficacia normale, 2.0 per superefficacie, 0.5 poco efficacie, 0 non ha effetto).
     */
	public double calcoloEffTipi(Pokemon difensore) {
		double eff = 1;
		EnumTipi[] x2 = this.getSuperEff();
		EnumTipi[] x05 = this.getPocoEff();
		EnumTipi[] x0 = this.getNonEff();
		EnumTipi tipo1dif = difensore.getTipo1();
		EnumTipi tipo2dif = difensore.getTipo2();
		if(tipo1dif != null) {for(EnumTipi a : x2){if (a == tipo1dif){eff = eff * 2;}}}
		if(tipo2dif != null) {for(EnumTipi a : x2){if (a == tipo2dif){eff = eff * 2;}}}
		if(tipo1dif != null) {for(EnumTipi a : x05){if (a == tipo1dif){eff = eff * 0.5;}}}
		if(tipo2dif != null) {for(EnumTipi a : x05){if (a == tipo2dif){eff = eff * 0.5;}}}
		if(tipo1dif != null) {for(EnumTipi a : x0){if (a == tipo1dif){eff = 0;}}}
		if(tipo2dif != null) {for(EnumTipi a : x0){if (a == tipo2dif){eff = 0;}}}
		return eff;
	}
	
    /**
     * Calcola il danno di una mossa su un Pokemon difensore.
     * <br> Il danno viene calcolato in base alle statistiche dei pokemon,
     * la debolezza/resistenza del pokemon difensore rispetto alla mossa usata e
     * un moltiplicatore randomico.
     * <br> Infine se una mossa e' STAB (ovvero che il tipo della mossa e' uguale al tipo del
     * pokemon attaccante che usa la mossa, il valore STAB e' un moltiplicatore per 2).
     *
     * @param attaccante	Il Pokemon che attacca.
     * @param stAtt			Statistica di attacco dell'attaccante.
     * @param difensore		Il Pokemon che difende.
     * @param stDef			Statistica di difesa del difensore.
     * @return				Il danno inflitto al Pokemon difensore.
     */
	public int dannoAttacco(Pokemon attaccante, int stAtt, Pokemon difensore, int stDef) {
		Random r = new Random();
		int nCasuale = r.nextInt(16) +85;  //moltiplicatore randomico
		double danno=0;
		int STAB = 1;  //moltiplicatore stab
		double efficacia = calcoloEffTipi(difensore); //moltiplicatore efficacia tipo
		
		//controllo stab
		if (attaccante.getTipo1() == this.tipoMossa || attaccante.getTipo2() == this.tipoMossa) {
			STAB = 2;
		}
		//calcolo danno
		danno =  ((((((2*attaccante.getLivello())/5)+2)*potenza*(stAtt/stDef))/50)+2)*STAB*efficacia*nCasuale*2;
		int dannoInt = (int) Math.round(danno/100);
		return dannoInt;
	}
	
	
	/**
	 * Esegue un attacco di Stato che quindi va a modificare
	 * alcune statistiche (del pokemon attaccante e/o del pokemon difensore)
	 * a seconda della mossa utilizzata.
	 * 
	 * @param attaccante Il pokemon che attacca.
	 * @param statsAtk   Le statistiche del pokemon attaccante che verrano aumentate.
	 * @param difensore  Il pokemon che difende.
	 * @param statsDef   Le statistiche del pokemon difensore che verranno diminuite.
	 * @param potenza    Il valore di aumento/diminuzione delle statistiche (espresso in percentuale)
	 */
	public void attaccoStato(Pokemon attaccante, EnumStats[] statsAtk, Pokemon difensore, EnumStats[] statsDef, int potenza)
	{
		for (EnumStats statAtk : statsAtk)		//per ogni statistica del pokemon attaccante data in input
		{
			if(statAtk != null) 
			{
				int valore = attaccante.getStat(statAtk);			// si prende il valore iniziale della statistica
				int incremento = (int) (valore*potenza/100);		// si calcola l'incremento
				attaccante.setStat(statAtk, valore + incremento);	// si modifica il valore aggiungendo l'incremento
			}
		}
		
		for (EnumStats statDef : statsDef)		//per ogni statistica del pokemon difensore data in input
		{
			if(statDef != null) 
			{
				int valore = difensore.getStat(statDef);			//si prende il valore iniziale della statistica
				int decremento = (int) (valore*potenza/100);		//si calcola il decremento
				difensore.setStat(statDef, valore - decremento);	//si modifica il valore sottraendo il decremento
			}
		}
	}
}
