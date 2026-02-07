package pokemon;

import java.util.ArrayList;
import java.util.Random;

/**
 * La classe pokemon rappresenta i singoli pokemon nel gioco.
 */
public class Pokemon{
	//campi
	private EnumPokemon nomePokemon;
	private EnumTipi tipo1, tipo2;
	private int livello;
	private int ps;
	private int psMax;
	private int atk;
	private int def;
	private int spa;
	private int spd;
	private int spe;
	private Mossa[] mosseImparate = new Mossa[4];
	private ArrayList<EnumMosse> listaMosseDaImparare = new ArrayList<EnumMosse>();
	private MapPokemon pokedex = new MapPokemon();
	private MapMosse indexMosse = new MapMosse();
	private EnumPokemon evoluzione;
	private EnumMosse mossaDaImparare;
	private boolean possoImparare = false;
	private boolean possoEvolvere = false;
	
	//costruttori
	/**
	 * Crea un pokemon.
	 * @param nomePokemon	un {@link EnumPokemon} che indica il nome del pokemon da creare
	 */
	public Pokemon(EnumPokemon nomePokemon) {
		int[] stats = nomePokemon.getStats();
		this.nomePokemon = nomePokemon;
		this.tipo1 = nomePokemon.getTipiEnum()[0];
		if (nomePokemon.getTipiEnum().length > 1){ this.tipo2 = nomePokemon.getTipiEnum()[1]; }
		this.livello = stats[0];
		this.ps = stats[1];
		this.atk = stats[2];
		this.def = stats[3];
		this.spa = stats[4];
		this.spd = stats[5];
		this.spe = stats[6];
		this.psMax = this.ps;
		this.evoluzione = pokedex.getEvoluzione(nomePokemon);
		//insegno le mosse di base
		EnumMosse[] mosseBase = nomePokemon.getMosseBase();
		for (int i=0; i<mosseBase.length; i++)
		{
			this.imparaMossa(mosseBase[i]);
		}
		acquisisciListaMosseDaImparare();
		acquisisciMossaDaImparare();
	}
		
	/**
	 * Questo costruttore viene utlizzato per creare il pokemon evoluto.
	 * 
	 * @param nomePokemon			un {@link EnumPokemon} che indica il nome del pokemon evoluto
	 * @param livello				un {@link int} che indica il livello del pokemon da creare
	 * @param ps					un {@link int} che indica i ps del pokemon da creare
	 * @param psMax					un {@link int} che indica i psMax del pokemon da creare
	 * @param atk					un {@link int} che indica l' atk del pokemon da creare
	 * @param def					un {@link int} che indica la def del pokemon da creare
	 * @param spa					un {@link int} che indica lo spa del pokemon da creare
	 * @param spd					un {@link int} che indica la spd del pokemon da creare
	 * @param spe					un {@link int} che indica la spe del pokemon da creare
	 * @param mosseImparate			un array di {@link Mossa} che indica le mosse con le quali il pokemon verra' creato
	 * @param possoImparare			un {@link boolean} che indica se il pokemon puo imparare una mossa
	 * @param listaMosseDaImparare	una {@link ArrayList} di {@link EnumMosse} che indica le mosse che il pokemon puo' imparare
	 * @param mossaDaImparare		un {@link EnumMosse} che indica la prossima mossa da imparare
	 */
	public Pokemon(EnumPokemon nomePokemon, int livello, int ps, int psMax, 
											int atk, int def, int spa, int spd, int spe, 
											Mossa[] mosseImparate, boolean possoImparare,
											ArrayList<EnumMosse> listaMosseDaImparare,
											EnumMosse mossaDaImparare) {
		this.nomePokemon = nomePokemon;
		this.tipo1 = nomePokemon.getTipiEnum()[0];
		if (nomePokemon.getTipiEnum().length > 1){ this.tipo2 = nomePokemon.getTipiEnum()[1]; }
		this.livello = livello;
		this.ps = ps;
		this.atk = atk;
		this.def = def;
		this.spa = spa;
		this.spd = spd;
		this.spe = spe;
		this.psMax = psMax;
		this.evoluzione = pokedex.getEvoluzione(nomePokemon);
		
		this.possoImparare = possoImparare;
		this.listaMosseDaImparare = listaMosseDaImparare;
		this.mossaDaImparare = mossaDaImparare;
		
		//insegno al pokemon evoluto le mosse che aveva la sua forma precedente.
		if(mosseImparate[0] != null) { this.imparaMossa(mosseImparate[0].getNomeMossa());}
		if(mosseImparate[1] != null) { this.imparaMossa(mosseImparate[1].getNomeMossa());}
		if(mosseImparate[2] != null) { this.imparaMossa(mosseImparate[2].getNomeMossa());}
		if(mosseImparate[3] != null) { this.imparaMossa(mosseImparate[3].getNomeMossa());}
		
	}
	
	
	//metodi
	
	/** @return il nome del pokemon*/
	public EnumPokemon getNome() {
		return nomePokemon;
	}
	
	/** @return un {@link int} che indica il livello del pokemon*/
	public int getLivello() {
		return this.livello;
	}
	
	/** @return un {@link int} che indica i ps del pokemon*/
	public int getPS() {
		return this.ps;
	}
	
	/** @return un {@link int} che indica i psMax del pokemon*/
	public int getPSMax() {
		return this.psMax;
	}
	
	/** @return un {@link int} che indica l'atk del pokemon*/
	public int getATK() {
		return this.atk;
	}
	
	/** @return un {@link int} che indica la def del pokemon*/
	public int getDEF() {
		return this.def;
	}
	
	/** @return un {@link int} che indica lo spa del pokemon*/
	public int getSPA() {
		return this.spa;
	}
	
	/** @return un {@link int} che indica la spd del pokemon*/
	public int getSPD() {
		return this.spd;
	}
	
	/** @return un {@link int} che indica la spe del pokemon*/
	public int getSPE() {
		return this.spe;
	}
	
	/**
	 * Ritorna una statistica a seconda della statistica passata come parametro.
	 * @param stat	un {@link EnumStats} che indica la statistica da ritornare.
	 * @return		ritorna un {@link int} che e' il valore di una statistica.
	 */
	public int getStat(EnumStats stat) {
		if(stat == EnumStats.PS)  {return this.ps; }
		if(stat == EnumStats.ATK) {return this.atk;}
		if(stat == EnumStats.DEF) {return this.def;}
		if(stat == EnumStats.SPA) {return this.spa;}
		if(stat == EnumStats.SPD) {return this.spd;}
		if(stat == EnumStats.SPE) {return this.spe;}
		return 0;
	}
	
	/** @return un {@link EnumTipi} che indica il primo tipo di un pokemon.*/
	public EnumTipi getTipo1() {
		if (tipo1!= null) {
			return tipo1;
		}
		return null;
	}
	
	/** @return un {@link EnumTipi} che indica il secondo tipo di un pokemon.*/
	public EnumTipi getTipo2() {
		if (tipo2!= null) {
			return tipo2;
		}
		return null;
	}
	
	/** @return un arry di {@link Mossa} che indica le mosse imparate dal pokemon.*/
	public Mossa[] getMosseImparate() {
		return this.mosseImparate;
	}
	
	/** @return una {@link EnumMosse} che indica la prossima mossa che il pokemon puo' imparare.*/
	public EnumMosse getMossaDaImparare() {
		return this.mossaDaImparare;
	}
	
	/** @return un arrayList di {@link EnumMosse} che indica la lista di mosse che il pokemon puo' imparare*/
	public ArrayList<EnumMosse> getListaMosseDaImparare(){
		return listaMosseDaImparare;
	}
	
	/** @return un {@link boolean} che indica se il pokemon puo' imparare una nuova mossa*/
	public boolean getPossoImparare() {
		return this.possoImparare;
	}
	
	/** @return un {@link boolean} che indica se il pokeomon si puo' evolvere*/
	public boolean getPossoEvolvere() {
		return this.possoEvolvere;
	}
	
	/** @return un {@link EnumPokemon} che indica il nome dell'evoluzione*/
	public EnumPokemon getEvoluzione() {
		return this.evoluzione;
	}
	
	/**
	 * Setta il livello ad un nuovo valore fornito in input.
	 * @param livello	un {@link int} che indica il valore a cui deve essere settato il livello.
	 */
	public void setLivello(int livello) {
		this.livello = livello;
	}
	
	/**
	 * Setta i ps ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che non possano essere settati ad un valore negativo
	 * (sostituendo il valore negativo con zero) e che non possano
	 * superare il valore di psMax.
	 * 
	 * @param ps	un {@link int} che indica il valore a cui deve essere settati i ps.
	 */
	public void setPS(int ps)
	{
		this.ps = ps;
		if(this.ps > psMax) { this.ps = psMax; }
		if(this.ps < 0) { this.ps = 0; }
	}
	
	/**
	 * Setta i psMax ad un nuovo valore fornito in input.
	 * @param psMax		un {@link int} che indica il valore a cui devono essere settati i psMax.
	 */
	public void setPSMax(int psMax) {
		this.psMax = psMax;
	}
	
	/**
	 * Setta l'atk ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che il valore dell'atk non vada sotto ad 1.
	 * @param atk		un {@link int} che indica il valore a cui deve essere settato l'atk.
	 */
	public void setATK(int atk) {
		this.atk = atk;
		if(this.atk < 1) { this.atk = 1; }
	}
	
	/**
	 * Setta la def ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che il valore della def non vada sotto ad 1.
	 * @param def		un {@link int} che indica il valore a cui deve essere settata la def.
	 */
	public void setDEF(int def) {
		this.def = def;
		if(this.def < 1) { this.def = 1; }
	}
	
	/**
	 * Setta lo spa ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che il valore dello spa non vada sotto ad 1.
	 * @param spa		un {@link int} che indica il valore a cui deve essere settato lo spa.
	 */
	public void setSPA(int spa) {
		this.spa = spa;
		if(this.spa < 1) { this.spa = 1; }
	}
	
	/**
	 * Setta lo spd ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che il valore dello spd non vada sotto ad 1.
	 * @param spd		un {@link int} che indica il valore a cui deve essere settata la spd.
	 */
	public void setSPD(int spd) {
		this.spd = spd;
		if(this.spd < 1) { this.spd = 1; }
	}
	
	/**
	 * Setta lo spe ad un nuovo valore fornito in input.
	 * Il metodo fa in modo che il valore dello spe non vada sotto ad 1.
	 * @param spe		un {@link int} che indica il valore a cui deve essere settata la spe.
	 */
	public void setSPE(int spe) {
		this.spe = spe;
		if(this.spe < 1) { this.spe = 1; }
	}
	
	/**
	 * Setta una statistica a seconda della statistica passata come parametro.
	 * @param stat			un {@link EnumStats} che indica la statistica da settare.
	 * @param nuovoValore	un {@link int} che indica il nuovo valore della statistica passata in input
	 */
	public void setStat(EnumStats stat, int nuovoValore) { //per mosse di stato
		if(stat == EnumStats.PS)	{this.setPS(nuovoValore);}
		if(stat == EnumStats.ATK)	{this.setATK(nuovoValore);}
		if(stat == EnumStats.DEF)	{this.setDEF(nuovoValore);}
		if(stat == EnumStats.SPA)	{this.setSPA(nuovoValore);}
		if(stat == EnumStats.SPD)	{this.setSPD(nuovoValore);}
		if(stat == EnumStats.SPE)	{this.setSPE(nuovoValore);}
	}
	
	/**
	 * Setta la possibilita' di imparare o non imparare una nuova mossa.
	 * @param x		un {@link boolean} che permette al pokemon di imparare una nuova mossa (true) o non imparare una nuova mossa (false).
	 */
	public void setPossoImparare(boolean x) {
		this.possoImparare = x;
	}
	
	/**
	 * Setta la possibilita' di evolversi o non evolversi a secondo del {@link boolean} passato in input.
	 * @param x		un {@link boolean} che permette al pokemon di evolversi (true) o non evolversi (false).
	 */
	public void setPossoEvolvere(boolean x) {
		this.possoEvolvere = x;
	}
	
	
	/**
	 * Acquisisce le mosse che il pokemon puo imparare.
	 * Tutti i pokemon possono imparare le mosse di tipo normale.
	 * Oltre le mosse di tipo normale un pokemon puo' imparare mosse solo dei suoi tipi.
	 * Esempio:
	 * <br> - un pokemon di tipo Acqua puo' imparare solo mosse di tipo Acqua e Normali.
	 * <br> - un pokemon di tipo Fuoco-Volante puo' imparare solo mosse di tipo Fuoco, Volante e Normale.
	 */
	public void acquisisciListaMosseDaImparare() {
		for(int i=0; i<indexMosse.getMosseDelTipo(tipo1).size(); i++)
		{
			Mossa mossa = indexMosse.getMossa(indexMosse.getMosseDelTipo(tipo1).get(i));
			if (!verificaConoscenzaMossa(mossa))
			{
				listaMosseDaImparare.add(indexMosse.getMosseDelTipo(tipo1).get(i));
			}
		}
		
		for(int i=0; i<indexMosse.getMosseDelTipo(tipo2).size(); i++)
		{
			Mossa mossa = indexMosse.getMossa(indexMosse.getMosseDelTipo(tipo2).get(i));
			if (!verificaConoscenzaMossa(mossa))
			{
				listaMosseDaImparare.add(indexMosse.getMosseDelTipo(tipo2).get(i));
			}
		}
		
		if(tipo1 != EnumTipi.NORMALE && tipo2 != EnumTipi.NORMALE)
		{
			for(int i=0; i<indexMosse.getMosseDelTipo(EnumTipi.NORMALE).size(); i++)
			{
				Mossa mossa = indexMosse.getMossa(indexMosse.getMosseDelTipo(EnumTipi.NORMALE).get(i));
				if (!verificaConoscenzaMossa(mossa))
				{
					listaMosseDaImparare.add(indexMosse.getMosseDelTipo(EnumTipi.NORMALE).get(i));
				}
			}
		}
	}
	
	/**
	 * Impara la mossa data in input al pokemon.
	 * @param nomeMossaDaImparare		nome della mossa da imparare.
	 * @return							- true, se ha imparato la mossa <br> - false, se non ha imparato la mossa.
	 */
	public boolean imparaMossa(EnumMosse nomeMossaDaImparare) 
	{
		boolean imparata = false;
		Mossa mossa = indexMosse.getMossa(nomeMossaDaImparare);
		for (int i=0; i<mosseImparate.length; i++)
		{
			if (mosseImparate[i] == null)
			{
				mosseImparate[i] = mossa ;
				imparata = true;
				listaMosseDaImparare.remove(nomeMossaDaImparare);
				//System.out.println(this.getNomeString()+" ha imparato "+mossa.getNomeMossaString());
				return imparata;
			}
		}
		if (imparata == false && !verificaConoscenzaMossa(mossa))
		{
			//System.out.println("dimentica una mossa prima di impararne un altra");
			return imparata;
		}
		//System.out.println("conosce gia la mossa o non ha piu mosse da imparare");
		return imparata;
	}
	
	/**
	 * Dimentica la mossa data in input.
	 * @param nomeMossaDaDimenticare	un {@link EnumMosse} che indica la mossa da dimenticare.
	 * @return							- true, se ha dimenticato la mossa <br> - false, se non ha dimenticato la mossa
	 */
	public boolean dimenticaMossa(EnumMosse nomeMossaDaDimenticare)
	{
		Mossa m = indexMosse.getMossa(nomeMossaDaDimenticare);
		boolean dimenticata = false;
		if (!slotMossePieni()) { // neanche serve perche se gli slot non sono pieni il bottone edisabilitato
			dimenticata = false;
			return dimenticata;
		}
		for (int i=0; i<mosseImparate.length; i++)
		{
			if (mosseImparate[i] != null && mosseImparate[i].equals(m))
			{
				mosseImparate[i] = null;
				dimenticata = true;
				return dimenticata;
			}
		}
		return dimenticata;
	}
	
	/**
	 * @return	- true se il pokemon conosce 4 mosse. <br> - false se il pokemon puo' imparare altre mosse.
	 */
	public boolean slotMossePieni() {
		for (int i=0; i<getMosseImparate().length; i++)
		{
			if (getMosseImparate()[i] == null) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Verifica che il pokemon conosca la mossa.
	 * @param mossa		una {@link Mossa} che indica la mossa da verificare. 
	 * @return			- true, se conosce la mossa. <br> - false, se non conosce la mossa.
	 */
	public boolean verificaConoscenzaMossa(Mossa mossa) {
		for (int i=0; i<mosseImparate.length; i++)
		{
			if(mosseImparate[i] == mossa)
			{
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Usa la mossa data in input sull'obiettivo.
	 * @param mossa			una {@link Mossa} che indica la mossa da usare.
	 * @param obiettivo		un {@link Pokemon} che indica l'obiettivo della mossa.
	 */
	public void usaMossa(Mossa mossa, Pokemon obiettivo) {
		if (verificaConoscenzaMossa(mossa))
		{
			if(mossa.getCategoriaMossa() == EnumCategoriaMossa.FISICA)
			{
				int danno = mossa.dannoAttacco(this, this.atk, obiettivo, obiettivo.def);
				obiettivo.setPS(obiettivo.getPS() - danno);
			}
			if(mossa.getCategoriaMossa() == EnumCategoriaMossa.SPECIALE)
			{
				int danno = mossa.dannoAttacco(this, this.spa, obiettivo, obiettivo.spe);
				obiettivo.setPS(obiettivo.getPS() - danno);
			}
			if(mossa.getCategoriaMossa() == EnumCategoriaMossa.STATO)
			{
				//System.out.println(this+" uso mossa di stato");
				mossa.attaccoStato(this, mossa.getStatsDaModAtk() , obiettivo, mossa.getStatsDaModDef(), mossa.getPotenzaMossa());
			}	
		}
		else
		{
			System.out.println("non conosce la mossa");
		}
	}

	/**
	 * Acquisisce la prossima mossa da imparare prendendola dalla lista delle mosse
	 * da imparare e la salva in mossaDaImparare.
	 */
	public void acquisisciMossaDaImparare() {
		Random r = new Random();
		if (getListaMosseDaImparare().size() >1)
		{
			int nMossa = r.nextInt(this.getListaMosseDaImparare().size());
			this.mossaDaImparare = this.getListaMosseDaImparare().get(nMossa);
		}
		else
		{
			this.mossaDaImparare = null;
		}
	}
	
}
