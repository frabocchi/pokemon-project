package pokemon;

/**
 * Enumerazione che rappresenta i Pokemon disponibili nel gioco.
 * Questa enumerazione fornisce informazioni su ogni Pokémon,
 * inclusi il numero del pokedex, i tipi, le mosse base, le statistiche base
 * e i percorsi delle immagini per la rappresentazione (sia User che NPC).
 * @author Francesco Bocchi
 */
public enum EnumPokemon {
	/** pokemon seme*/
	BULBASAUR(1, new EnumTipi[]{EnumTipi.ERBA, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.GROWL}, new int[]{1, 45, 49, 49, 65, 65, 45},new String[]{"001.gif", "001b.gif"}),
	/** pokemon seme*/
	IVYSAUR(2, new EnumTipi[]{EnumTipi.ERBA, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.GROWL, EnumMosse.VINE_WHIP, EnumMosse.GROWTH}, new int[]{1, 60, 62, 63, 80, 80, 60},new String[]{"002.gif", "002b.gif"}),
	/** pokemon seme*/
	VENUSAUR(3, new EnumTipi[]{EnumTipi.ERBA, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.GROWTH, EnumMosse.VINE_WHIP, EnumMosse.PETAL_DANCE},new int[]{1, 80, 82, 83, 100, 100, 80},new String[]{"003.gif", "003b.gif"}),
	
	/** pokemon lucertola*/
	CHARMENDER(4, new EnumTipi[]{EnumTipi.FUOCO}, new EnumMosse[]{EnumMosse.SCRATCH, EnumMosse.GROWL}, new int[]{1, 39, 52, 43, 60, 50, 65}, new String[]{"004.gif", "004b.gif"}),
	/** pokemon fiamma*/
	CHARMELEON(5, new EnumTipi[]{EnumTipi.FUOCO}, new EnumMosse[]{EnumMosse.SCRATCH, EnumMosse.GROWL, EnumMosse.EMBER}, new int[]{1, 58, 64, 58, 80, 65, 80}, new String[]{"005.gif", "005b.gif"}),
	/** pokemon fiamma*/
	CHARIZARD(6, new EnumTipi[]{EnumTipi.FUOCO, EnumTipi.DRAGO}, new EnumMosse[]{EnumMosse.EMBER, EnumMosse.GROWL, EnumMosse.DRAGON_CLAW, EnumMosse.HEAT_WAVE}, new int[]{1, 78, 84, 78, 109, 85, 100}, new String[]{"006.gif", "006b.gif"}),
	
	/** pokemon tartaghina*/
	SQUIRTLE(7, new EnumTipi[]{EnumTipi.ACQUA}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.TAIL_WHIP}, new int[]{1, 44, 48, 65, 50, 64, 43}, new String[]{"007.gif", "007b.gif"}),
	/** pokemon tartaruga*/
	WARTORTLE(8, new EnumTipi[]{EnumTipi.ACQUA}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.GROWL, EnumMosse.WATER_GUN, EnumMosse.WITHDRAW}, new int[]{1, 59, 63, 80, 65, 80, 58}, new String[]{"008.gif", "008b.gif"}),
	/** pokemon crostaceo*/
	BLASTOISE(9, new EnumTipi[]{EnumTipi.ACQUA}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.GROWL, EnumMosse.WATER_GUN, EnumMosse.WITHDRAW}, new int[]{1, 79, 83, 100, 85, 105, 78}, new String[]{"009.gif", "009b.gif"}),
	
	/** pokemon topo*/
	PIKACHU(10, new EnumTipi[]{EnumTipi.ELETTRO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.THUNDER_PUNCH, EnumMosse.THUNDER_SCHOCK, null}, new int[]{1, 35, 55, 40, 50, 50, 90}, new String[]{"025.gif", "025b.gif"}),
	/** pokemon topo*/
	RAICHU(11, new EnumTipi[]{EnumTipi.ELETTRO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.THUNDER_PUNCH, EnumMosse.THUNDER_SCHOCK, null}, new int[]{1, 60, 90, 55, 90, 80, 110}, new String[]{"026.gif", "026b.gif"}),

	/** pokemon gelo*/
	ARTICUNO(12, new EnumTipi[]{EnumTipi.GHIACCIO, EnumTipi.VOLANTE}, new EnumMosse[]{EnumMosse.PECK, EnumMosse.AURORA_BEAM}, new int[]{1, 90, 85, 100, 95, 125, 85}, new String[]{"144.gif", "144b.gif"}),
	
	/** pokemon genetico*/
	MEWTWO(13, new EnumTipi[]{EnumTipi.PSICO, EnumTipi.LOTTA}, new EnumMosse[]{EnumMosse.AGILITY, EnumMosse.KARATE_CHOP, EnumMosse.PSYBEAM}, new int[]{1, 106, 110, 90, 154, 90, 130}, new String[]{"150.gif", "150b.gif"}),
	
	/** pokemon farfalla*/
	BUTTERFREE(14, new EnumTipi[]{EnumTipi.COLEOTTERO, EnumTipi.VOLANTE}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.LEECH_LIFE}, new int[]{1, 60, 45, 50, 90, 80, 70}, new String[]{"012.gif", "012b.gif"}),
	
	/** pokemon serpesasso*/
	ONIX(15, new EnumTipi[]{EnumTipi.ROCCIA, EnumTipi.TERRA}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.ROCK_SLIDE}, new int[]{1, 35, 45, 160, 30, 45, 70}, new String[]{"095.gif", "095b.gif"}),
	
	/** pokemon gas*/
	GASTLY(16, new EnumTipi[]{EnumTipi.SPETTRO, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.LICK}, new int[]{1, 30, 35, 30, 100, 35, 80}, new String[]{"092.gif", "092b.gif"}),
	/** pokemon gas*/
	HAUNTER(17, new EnumTipi[]{EnumTipi.SPETTRO, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.LICK}, new int[]{1, 45, 50, 45, 115, 55, 95}, new String[]{"093.gif", "093b.gif"}),
	/** pokemon ombra*/
	GENGAR(18, new EnumTipi[]{EnumTipi.SPETTRO, EnumTipi.VELENO}, new EnumMosse[]{EnumMosse.TACKLE, EnumMosse.LICK, EnumMosse.SHADOW_BALL}, new int[]{1, 60, 65, 60, 130, 75, 110}, new String[]{"094.gif", "094b.gif"});
	
	//campi
	private EnumTipi[] tipi;
	private int numPokedex;
	private EnumMosse[] mosseBase;
	private int[] stats;
	private String[] immagini;
	
	
	//costruttore
	/**
	 * Costruttore per l'enumerazione EnumPokemon.
	 * 
	 * @param numPokedex	numero del pokemon nel pokedex.
	 * @param tipi 			un array di {@link EnumTipi} che indica i tipi del pokemon (max 2 tipi).
	 * @param mosseBase		un array di {@link EnumMosse} che indica le mosse base del pokemon.
	 * @param stats 		un array di {@link int} che indica le statistiche base del pokemon.
	 * @param immagini		un array di {@link String} che indica i percorsi delle immagini per la rappresentazione (sia User che NPC).
	 */
	EnumPokemon(int numPokedex , EnumTipi[] tipi, EnumMosse[] mosseBase, int[] stats, String[] immagini) {
		this.numPokedex = numPokedex;
		this.tipi = tipi;
		this.mosseBase = mosseBase;
		this.immagini = immagini;
		this.stats = stats;
	}
	
	
	//metodi
	
	/**
	 * Restituisce il numero del pokedex.
	 * @return	un {@link int} che indica il numero del pokemon nel pokedex.
	 */
	public int getNumPokedex() {
		return numPokedex;
	}
	
	/**
	 * Restituisce i tipi di un pokemon.
	 * @return	un array di {@link EnumTipi} che indicano i tipi del pokemon.
	 */
	public EnumTipi[] getTipiEnum() {
		return tipi;
	}
	
	/**
	 * Restituisce le mosse base di un pokemon.
	 * @return	un array di {@link EnumMosse} che indicano le mosse base del pokemon.
	 */
	public EnumMosse[] getMosseBase() {
		return mosseBase;
	}
	
	/**
	 * Restituisce le statistiche base di un pokemon.
	 * @return	un array di {@link int} che indicano le statistiche del pokemon.
	 */
	public int[] getStats() {
		return stats;
	}
	
	/**
	 * Restituisce l'immagine User di un pokemon.
	 * @return	il percorso dell'immagine User sottoforma di {@link String}.
	 */
	public String getImageUser() {
		return immagini[1];
	}
	
	/**
	 * Restituisce l'immagine NPC di un pokemon.
	 * @return	il percorso dell'immagine NPC sottoforma di {@link String}.
	 */
	public String getImageNPC() {
		return immagini[0];
	}
}
