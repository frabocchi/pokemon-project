package pokemon;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Observable;
import java.util.Random;

/**
 * Il Model
 * @author Francesco Bocchi
 */
@SuppressWarnings("deprecation")
public class Model extends Observable{
	//campi
	private Pokemon[] squadraUser = new Pokemon[] {new Pokemon(EnumPokemon.BULBASAUR), null, null, null, null, null};
	private Pokemon[] squadraNPC = new Pokemon[] {new Pokemon(EnumPokemon.CHARMENDER), null, null, null, null, null};
	private Pokemon pInUsoUser;
	private Pokemon pInUsoNPC;
	private String nomeGiocatore;
	private static int numAvversario = 0;
	private String txt;
	
	/**
	 * costruttore
	 */
	public Model() {
		setPInUsoUser(this.squadraUser[0]);
		generaSquadraNPC();
		setPInUsoNPC(this.squadraNPC[0]);
	}
	
	
	//metodi
	
	/** @return	pokemon in uso User */
	public Pokemon getPInUsoUser() {
		return pInUsoUser;
	}
	/** @return pokemon in uso NPC */
	public Pokemon getPInUsoNPC() {
		return pInUsoNPC;
	}
	/** @return squadra User */
	public Pokemon[] getSquadraUser() {
		return this.squadraUser;
	}
	/** @return squadra NPC */
	public Pokemon[] getSquadraNPC() {
		return squadraNPC;
	}
	/** @return txt */
	public String getTxt() {
		return txt;
	}
	/** @return numumero avversario */
	public int getNumAvversario() {
		return numAvversario;
	}
	/** @return nome giocatore */
	public String getNomeGiocatore() {
		return nomeGiocatore;
	}
	
	/**
	 * set nome giocatore
	 * @param s	nuovo nome
	 */
	public void setNomeGiocatore(String s) {
		this.nomeGiocatore = s;
	}
	
	/**
	 * set txt
	 * @param s	nuovo txt
	 */
	public void setTxt(String s) {
		this.txt = s;
        setChanged();
        notifyObservers();
	}
	
	/**
	 * set pokemon in uso User
	 * @param p	nuovo pokemon in uso User
	 */
	public void setPInUsoUser(Pokemon p) {
		this.pInUsoUser = p;
        setChanged();
        notifyObservers();
	}
	
	/**
	 * set pokemon in uso NPC
	 * @param p	nuovo pokemon in uso NPC
	 */
	public void setPInUsoNPC(Pokemon p) {
		this.pInUsoNPC = p;
        setChanged();
        notifyObservers();
	}
	
	/**
	 * set squadra User
	 * @param index indice
	 * @param p	pokemon
	 */
	public void setSquadraUser(int index, Pokemon p) {
		this.squadraUser[index] = p;
        setChanged();
        notifyObservers();
	}
	
	/**
	 * Cambia il pokemon in uso User con un altro pokemon della squadra User.
	 * @param slot	un {@link int} che rappresenta lo slot del nuovo pokemon che scendera' in campo.
	 */
	public void cambiaPokemonUser(int slot) {
		Pokemon exPokemon = getPInUsoUser();
		this.setPInUsoUser(squadraUser[slot]);
		if (esausto(exPokemon)){
			setTxt(getTxt()+"\n"+exPokemon.getNome()+" e' esausto\nVai "+getPInUsoUser().getNome()+" tocca a te !!");
		}
		else {
			setTxt(exPokemon.getNome()+" e' ora di rientrare !!\nVai "+getPInUsoUser().getNome()+" tocca a te !!");
		}
	}
	
	/**
	 * Cambia il pokemon in uso NPC con un altro pokemon della squadra NPC.
	 * @param slot	un {@link int} che rappresenta lo slot del nuovo pokemon che scendera' in campo.
	 */
	public void cambiaPokemonNPC(int slot) {
		Pokemon exPokemon = getPInUsoNPC();
		this.setPInUsoNPC(squadraNPC[slot]);	
		if (esausto(exPokemon)) {
			setTxt(getTxt()+"\n"+exPokemon.getNome()+" nemico e' esausto\nEntra in campo "+getPInUsoNPC().getNome()+" nemico !!");
		}
		else {
			setTxt(exPokemon.getNome()+" nemico e' ora di rientrare !!\n"+getPInUsoNPC().getNome()+" nemico entra in campo !!");
		}
	}
	
	/**
	 * Gestisce uno scontro tra pokemon.
	 * Controlla se i pokemon sono esausti e se uno dei giocatori ha vinto.
	 * @param mossa	una {@link Mossa} che indica la mossa che il pokemon attaccante sta usando.
	 * @return	- false se un giocatore ha perso, senno true
	 */
	public boolean scontro(Mossa mossa) {
		Random r = new Random();
		int probIntel = r.nextInt(100);
		
		if (probIntel <= 20)
		{
			//System.out.println("mossa intelligente");
			int indexRandomMossa = getMossaMiglioreNPC();
			ordineAttacco(mossa, pInUsoNPC.getMosseImparate()[indexRandomMossa]);
		}
		else
		{
			//System.out.println("mossa Random");
			int indexRandomMossa = getIndexRandomMossaNPC();
			ordineAttacco(mossa, pInUsoNPC.getMosseImparate()[indexRandomMossa]);
		}
		
		
		if (esausto(pInUsoNPC))
		{
			aumentoLivelloUser();
			if(!haPerso(squadraNPC))
			{	
				int indexPokemonVivo = getIndexPokemonInVita(squadraNPC);
				cambiaPokemonNPC(indexPokemonVivo);
				return true;
			}
			else
			{
				nuovaBattaglia();
				return false;
			}
		}
		
		if (esausto(pInUsoUser))
		{
			aumentoLivelloNPC(pInUsoNPC);
			if(!haPerso(squadraUser))
			{	
				int indexPokemonVivo = getIndexPokemonInVita(squadraUser);
				cambiaPokemonUser(indexPokemonVivo);
				return true;
			}
			else
			{
				String s = null;
				try {
					s = leggiRecord();
				} catch (IOException e) {
					e.printStackTrace();
				}
				scriviRecord(s);
				return false;
			}
		}
		return true;
	}

	/**
	 * Stabilisce l'ordine di attacco ed esegue gli attacchi.
	 * @param mUser		una {@link Mossa} che indica la mossa d'attacco del User
	 * @param mNPC		una {@link Mossa} che indica la mossa d'attacco del NPC
	 */
	public void ordineAttacco(Mossa mUser, Mossa mNPC) {
		Random r = new Random();
		int probabilita = r.nextInt(100);
		int velocitaUser = pInUsoUser.getSPE();
		int velocitaNPC = pInUsoNPC.getSPE();
		
		Object eff1;
		Object eff2;
		
		if(mUser.getCategoriaMossa() == EnumCategoriaMossa.STATO) {
			eff1 = "(mossa di stato) -- ";
		}
		else {
			eff1 = mUser.calcoloEffTipi(pInUsoNPC);
		}
		
		if(mNPC.getCategoriaMossa() == EnumCategoriaMossa.STATO) {
			eff2 = "(mossa di stato) -- ";
		}
		else {
			eff2 = mNPC.calcoloEffTipi(pInUsoUser);
		}

		if (velocitaUser == velocitaNPC) //serve per evitare che, se le velocita' sono uguali, attacca sempre lo stesso pokemon.
		{
			int aumentoCasuale = r.nextInt(2);
			if (aumentoCasuale == 0)
			{
				velocitaUser++;
			}
			if(aumentoCasuale == 1)
			{
				velocitaNPC++;
			}
		}
		
		if (probabilita < 20)
		{
			velocitaUser = pInUsoNPC.getSPE();
			velocitaNPC = pInUsoUser.getSPE();
		}
		
		if (velocitaUser > velocitaNPC)
		{
			pInUsoUser.usaMossa(mUser, pInUsoNPC);
			if(!esausto(pInUsoNPC))
			{
				pInUsoNPC.usaMossa(mNPC, pInUsoUser);
				setTxt(String.format("%s sta usando %s %s\n%s nemico sta usando %s %s", pInUsoUser.getNome(), mUser.getNomeMossa(), eff1, pInUsoNPC.getNome(), mNPC.getNomeMossa(), eff2));
			}
			else
			{
				setTxt(String.format("%s sta usando %s %s", pInUsoUser.getNome(), mUser.getNomeMossa(), eff1));
			}
		}
		if (velocitaUser < velocitaNPC)
		{
			pInUsoNPC.usaMossa(mNPC, pInUsoUser);
			if(!esausto(pInUsoUser))
			{
				pInUsoUser.usaMossa(mUser, pInUsoNPC);
				setTxt(String.format("%s nemico sta usando %s %s\n%s sta usando %s %s", pInUsoNPC.getNome(), mNPC.getNomeMossa(), eff2, pInUsoUser.getNome(), mUser.getNomeMossa(), eff1));
			}
			else
			{
				setTxt(String.format("%s nemico sta usando %s %s", pInUsoNPC.getNome(), mNPC.getNomeMossa(), eff2));
			}
		}
	}
	
	/** Aumenta livello pokemon User */
	public void aumentoLivelloUser() {
		Random r = new Random();
		int r_ps = r.nextInt(5);
		pInUsoUser.setLivello(pInUsoUser.getLivello()+1);
		pInUsoUser.setPSMax( pInUsoUser.getPSMax() + r_ps);
		pInUsoUser.setPS ( pInUsoUser.getPS() + r_ps);
		pInUsoUser.setATK( pInUsoUser.getATK() + r.nextInt(5));
		pInUsoUser.setDEF( pInUsoUser.getDEF() + r.nextInt(5));
		pInUsoUser.setSPA( pInUsoUser.getSPA() + r.nextInt(5));
		pInUsoUser.setSPD( pInUsoUser.getSPD() + r.nextInt(5));
		pInUsoUser.setSPE( pInUsoUser.getSPE() + r.nextInt(5));
		
		pInUsoUser.acquisisciMossaDaImparare();
		pInUsoUser.setPossoImparare(true);
        setChanged();
        notifyObservers();
	}

	/**
	 * Aumenta il livello di un pokemon NPC e al 60% gli insegna una mossa.
	 * @param pokemon	un {@link Pokemon} al quale aumentare le statistiche.
	 */
	public void aumentoLivelloNPC(Pokemon pokemon) {
		Random r = new Random();
		int r_ps = r.nextInt(5);
		pokemon.setLivello(pokemon.getLivello()+1);
		pokemon.setPSMax( pokemon.getPSMax() + r_ps);
		pokemon.setPS( pokemon.getPS() + r_ps);
		pokemon.setATK( pokemon.getATK() + r.nextInt(5));
		pokemon.setDEF( pokemon.getDEF() + r.nextInt(5));
		pokemon.setSPA( pokemon.getSPA() + r.nextInt(5));
		pokemon.setSPD( pokemon.getSPD() + r.nextInt(5));
		pokemon.setSPE( pokemon.getSPE() + r.nextInt(5));
		
		int probImparaMossa = r.nextInt(100);
		if (probImparaMossa > 40)
		{
			imparaMossaNPC();
		}
        setChanged();
        notifyObservers();
	}
	
	/** impara al pokemon User la mossa disponibile all'apprendimento */
	public void imparaMossaUser() {
		boolean imparata = pInUsoUser.imparaMossa(pInUsoUser.getMossaDaImparare());
		if (imparata == true)
		{
			pInUsoUser.setPossoImparare(false);
			pInUsoUser.acquisisciMossaDaImparare();
	        setChanged();
	        notifyObservers();
		}
		else
		{
			setTxt("non puoi imparare una mossa se gia' la conosci\no se hai tutti gli slot mosse pieni...\ndimentica una mossa prima di impararne un altra...");
		}
	}

	/**
	 * Impara una mossa random al pokemon NPC.
	 * Se il pokemon ha 4 mosse la probabilita' che 
	 * dimentichi una mossa per impararne una nuova e' del 40%.
	 * Infine acquisisce una nuova mossa
	 * (indipendentemente dal fatto che la mossa precedente sia stata imparata o meno).
	 */
	public void imparaMossaNPC() {
		Random r = new Random();
		int probCambiaMossa = r.nextInt(100);
		if (probCambiaMossa > 60)
		{
			int slotCasuale = r.nextInt(4);
			if (pInUsoNPC.getMosseImparate()[slotCasuale] != null)
			{
				pInUsoNPC.dimenticaMossa(pInUsoNPC.getMosseImparate()[slotCasuale].getNomeMossa());
			}
		}
		pInUsoNPC.imparaMossa(pInUsoNPC.getMossaDaImparare());
		pInUsoNPC.acquisisciMossaDaImparare();
	}
	
	/**
	 * dimentica la mossa corrispondente all' indice dato in input
	 * @param i indice
	 */
	public void dimenticaMossa(int i) {
		EnumMosse mossa = pInUsoUser.getMosseImparate()[i].getNomeMossa();
		boolean dimenticata = pInUsoUser.dimenticaMossa(mossa);
		if(dimenticata)
		{
			String s = pInUsoUser.getNome()+" ha dimenticato "+ mossa;
			setTxt(s);
		}
	}
	
	/** fa evolvere un pokemon */
	public void evoluzione() {
		/*
		 * Aumento tutte le statistiche di un valore random compreso tra 15 e 25.
		 * 
		 * Volendo potrei passare nel costruttore del pokemon evoluto, invece che i ps attuali, i psMax 
		 * in modo che il pokemon quando si evolve recupera tutta la sua salute.
		 * (questa cosa potrebbe creare un vantaggio nel gioco a chi prende i pokemon inizialmente
		 * piu deboli bilanciando un po' il gioco).
		 * 
		 * Nel costruttore passiamo anche le mosse attuali del pokemon
		 * e lo stato dell'apprendimento delle mosse, in modo tale che se un pokemon
		 * prima di evolversi puo' imparare una mossa anche la sua evoluzione
		 * potra' imparare quella mossa.
		 */
		int i = getIndexPokemonInUsoUser();
		Random r = new Random();
		int aumentoRandom = 15 + r.nextInt(11);
		squadraUser[i] = new Pokemon(pInUsoUser.getEvoluzione(),
				pInUsoUser.getLivello() +1,
				pInUsoUser.getPS()+aumentoRandom, pInUsoUser.getPSMax()+aumentoRandom,
				pInUsoUser.getATK()+aumentoRandom, pInUsoUser.getDEF()+aumentoRandom, 
				pInUsoUser.getSPA()+aumentoRandom, pInUsoUser.getSPD()+aumentoRandom, 
				pInUsoUser.getSPE()+aumentoRandom, 
				pInUsoUser.getMosseImparate(), pInUsoUser.getPossoImparare(),
				pInUsoUser.getListaMosseDaImparare(), pInUsoUser.getMossaDaImparare());
		cambiaPokemonUser(i);
        setChanged();
        notifyObservers();
	}
	
	/**
	 * @param pokemon	un {@link Pokemon} 
	 * @return			- true, se i ps del pokemon sono minori o uguali a zero <br> -false, se i ps del pokemon sono maggiori di zero.
	 */
	public boolean esausto(Pokemon pokemon){
		if (pokemon.getPS() <= 0) {
			return true;
		}
		return false;
	}	
	
	/**
	 * Verifica se ci sono pokemon in vita nella squadra.
	 * @param squadra	un array di {@link Pokemon}
	 * @return			- true, se la squadra data in input ha perso <br> - false, se la squadra data in input non ha perso
	 */
	public boolean haPerso(Pokemon[] squadra) {
		for(int i=0; i<squadra.length; i++)
		{
			if(squadra[i] != null && !esausto(squadra[i])) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Trova il pokemon nella squadra.
	 * @return	un {@link int} che indica l'indice del pokemon in uso.
	 * 			Se il pokemon in Uso non è nella squadra ritorna -1.
	 */
	public int getIndexPokemonInUsoUser() {
		for (int i=0; i<squadraUser.length; i++)
		{
			if (pInUsoUser.equals(squadraUser[i]))
			{
				return i;
			}
		}
		return -1;
	}
	
	/**
	 * Trova il primo pokemon in vita tra i pokemon della squadra.
	 * @param sqPokemon		prende in input un array di {@link Pokemon} cioe' una squadra pokemon.
	 * @return				un {@link int} che indica l'indice del primo pokemon che e' ancora in vita.
	 * 						Se nessun pokemon della squadra è in vita ritorna -1.
	 */
	public int getIndexPokemonInVita(Pokemon[]sqPokemon) {
		for(int i=0; i<sqPokemon.length; i++)
		{
			if(sqPokemon[i] != null && sqPokemon[i].getPS() > 0) { return i; }
		}
		return -1;
	}	
	
	/** 
	 * @return	un {@link int} che indica l'indice di una mossa casuale tra le mosse conosciute dal pokemon NPC.
	 */
	public int getIndexRandomMossaNPC() {
		Random nMossa = new Random();
		int numMosse=0;
		for(int i=0; i<pInUsoNPC.getMosseImparate().length; i++)
		{
			if(pInUsoNPC.getMosseImparate()[i] != null)
			{
				numMosse++;
			}
		}
		return nMossa.nextInt(numMosse);
	}
	
	/**
	 * @return	un {@link int} che indica l'indice della mossa che fa piu' danni al pokemon User, tra le mosse che il pokemon NPC conosce.
	 */
	public int getMossaMiglioreNPC() {
		int dannoMax = 0;
		int indexMossaMax = 0;
		for (int i=0; i<pInUsoNPC.getMosseImparate().length; i++)
		{
			if(pInUsoNPC.getMosseImparate()[i] != null)
			{
				int danno = 0;
				if (pInUsoNPC.getMosseImparate()[i].getCategoriaMossa() == EnumCategoriaMossa.FISICA)
				{
					danno = pInUsoNPC.getMosseImparate()[i].dannoAttacco(pInUsoNPC, pInUsoNPC.getATK(), pInUsoUser, pInUsoUser.getDEF());
				}
				if (pInUsoNPC.getMosseImparate()[i].getCategoriaMossa() == EnumCategoriaMossa.SPECIALE)
				{
					danno = pInUsoNPC.getMosseImparate()[i].dannoAttacco(pInUsoNPC, pInUsoNPC.getSPA(), pInUsoUser, pInUsoUser.getSPD());
				}
				
				if (danno >= dannoMax) 
				{
					dannoMax = danno;
					indexMossaMax = i;
				}
			}
		}
		return indexMossaMax;
	}

	/**
	 * Genera una squadra NPC
	 */
	public void generaSquadraNPC() {
		int livelloMax = 1;
		int livello = 1;
		for(int i=0; i<squadraUser.length; i++)
		{
			if(squadraUser[i] != null) {
				livello = squadraUser[i].getLivello();
			}
			if (livello > livelloMax) {
				livelloMax = livello;
			}
		}
		Random r = new Random();
		for(int i=0; i<6; i++) {
			int nCasuale = r.nextInt(EnumPokemon.values().length);
			squadraNPC[i] = new Pokemon(EnumPokemon.values()[nCasuale]);
			if(livelloMax > 1) {
				for(int j=0; j<livelloMax; j++)
				{
					int prob = r.nextInt(100);
					if(prob > 40)
					{
						aumentoLivelloNPC(squadraNPC[i]); 
					}
				}
			}
		}
	}

	/** crea una nuova battaglia */
	public void nuovaBattaglia() {
		numAvversario++;
		for(int i=0; i<squadraUser.length; i++)
		{
			if(squadraUser[i] != null && squadraUser[i].getPS() > 0)
			{
				this.pInUsoUser = squadraUser[i];
				cambiaPokemonUser(i);
				break;
			} 
		}
		generaSquadraNPC();
		this.pInUsoNPC = this.squadraNPC[0];
        setChanged();
        notifyObservers();
	}
	
	/**
	 * Scrive sul file "record.txt" i nuovi record.
	 * @param s	prende in input una stringa con i nuovi record.
	 */
	public void scriviRecord(String s) {
        try {
            FileWriter writer = new FileWriter("record.txt");
            writer.write(s);
            writer.close();
        } catch (IOException e) {
            System.err.println("Errore durante la scrittura su file: " + e.getMessage());
        }
	}
	
	/**
	 * legge il file "record.txt" dove sono salvati i 10 migliori risultati fatti sul gioco.
	 * @return ritorna		la nuova stringa da salvare tenendo conto del risultato dell'ultima partita terminata.
	 * @throws IOException	se si verifica un errore durante la lettura del file.
	 */
	public String leggiRecord() throws IOException {
	    StringBuilder contenuto = new StringBuilder();
	    BufferedReader reader = new BufferedReader(new FileReader("record.txt"));
	    String r;
	    while ((r = reader.readLine()) != null) {
	        contenuto.append(r).append("\n");
	    }
	    String[] file = contenuto.toString().split("\n");
	    String s = "";
	    boolean aggiunto = false;
	    int pos=0;
	    
	    for (int i=0; i<file.length; i++)
	    {
	    	String[] riga = file[i].split(",");
	    	Integer num = Integer.parseInt(riga[1]);
	    	
	    	pos = pos+1;
	    	
	    	if(numAvversario > num && aggiunto == false)
	    	{
	    		s = s+nomeGiocatore+ ","+numAvversario+"\n";
	    		aggiunto = true;
	    		pos= pos+1;
	    	}
	    	
	    	if(pos < 11) {
	    		s= s+riga[0].toString()+","+riga[1]+"\n";
	    	}
	    }
	    reader.close();
	    return s;
	}
}
