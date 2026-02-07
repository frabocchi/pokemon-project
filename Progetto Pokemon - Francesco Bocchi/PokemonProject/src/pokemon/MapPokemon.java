package pokemon;

import java.util.HashMap;

/**
 * Questa classe rappresenta una mappa delle evoluzioni dei Pokémon.
 * <br> Utilizza un {@link java.util.HashMap} per memorizzare coppie chiave-valore,
 * dove la chiave è un {@link EnumPokemon} che rappresenta un Pokémon 
 * e il valore è un altro {@link EnumPokemon} che rappresenta la sua forma evoluta.
 * @author Francesco Bocchi
 */
public class MapPokemon {
	//campi
	private HashMap<EnumPokemon, EnumPokemon> pokedex = new HashMap<EnumPokemon, EnumPokemon>();
	
	
	//costruttore
	/**
	 * Costruttore, popola la mappa con coppie chiave-valore,
	 * dove la chiave è un {@link EnumPokemon} che rappresenta un Pokémon 
	 * e il valore è un altro {@link EnumPokemon} che rappresenta la sua forma evoluta.
	 */
	public MapPokemon() {
		pokedex.put(EnumPokemon.BULBASAUR, EnumPokemon.IVYSAUR);
		pokedex.put(EnumPokemon.IVYSAUR, EnumPokemon.VENUSAUR);
		pokedex.put(EnumPokemon.VENUSAUR, null);
		
		pokedex.put(EnumPokemon.CHARMENDER, EnumPokemon.CHARMELEON);
		pokedex.put(EnumPokemon.CHARMELEON, EnumPokemon.CHARIZARD);
		pokedex.put(EnumPokemon.CHARIZARD, null);
		
		pokedex.put(EnumPokemon.SQUIRTLE, EnumPokemon.WARTORTLE);
		pokedex.put(EnumPokemon.WARTORTLE, EnumPokemon.BLASTOISE);
		pokedex.put(EnumPokemon.BLASTOISE, null);
		
		pokedex.put(EnumPokemon.PIKACHU, EnumPokemon.RAICHU);
		pokedex.put(EnumPokemon.RAICHU, null);
		
		pokedex.put(EnumPokemon.ARTICUNO, null);
		pokedex.put(EnumPokemon.MEWTWO, null);
		
		pokedex.put(EnumPokemon.BUTTERFREE, null);
		
		pokedex.put(EnumPokemon.ONIX, null);
		
		pokedex.put(EnumPokemon.GASTLY, EnumPokemon.HAUNTER);
		pokedex.put(EnumPokemon.HAUNTER, EnumPokemon.GENGAR);
		pokedex.put(EnumPokemon.GENGAR, null);
	}
	
	
	//metodi
	
    /**
     * Recupera la forma evoluta di un determinato Pokémon.
     *
     * @param nomePokemon	un {@link EnumPokemon} che indica il Pokémon per cui trovare l'evoluzione.
     * @return 				un {@link EnumPokemon} che indica la forma evoluta del Pokémon fornito, o null se il pokemon non puo' piu' evolversi.
     */
	public EnumPokemon getEvoluzione(EnumPokemon nomePokemon) {
		return pokedex.get(nomePokemon);
	}
}
