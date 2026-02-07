package pokemon;

import java.util.HashMap;

/**
 * Questa classe rappresenta una mappa dei tipi.
 * <br> Utilizza un {@link java.util.HashMap} per memorizzare coppie chiave-valore,
 * dove la chiave è un {@link EnumTipi} che rappresenta un tipo
 * e il valore è array bidimensionale di {@link EnumTipi} che
 * comprende i tipi per cui il tipo della chiave è rispettivamente 
 * poco efficace, superefficace, non efficace.
 * @author Francesco Bocchi
 */
public class MapTipi {
	//campi
	private HashMap<EnumTipi, EnumTipi[][]> mapTipi = new HashMap<EnumTipi, EnumTipi[][]>();
	
	
	//costruttore
	/**
	 * Costruttore, popola la mappa con un tipo come chiave e come valori (in ordine)
	 * i tipi sui quali è poco efficace,
	 * quelli su cui è superefficace, 
	 * quelli su cui non è efficace.
	 */
	public MapTipi() {
		mapTipi.put(EnumTipi.NORMALE, new EnumTipi[][]{ {EnumTipi.ROCCIA},{null},{EnumTipi.SPETTRO} });
		mapTipi.put(EnumTipi.LOTTA, new EnumTipi[][]{ {EnumTipi.VOLANTE, EnumTipi.VELENO, EnumTipi.COLEOTTERO},{EnumTipi.NORMALE, EnumTipi.ROCCIA, EnumTipi.GHIACCIO},{EnumTipi.SPETTRO} });
		mapTipi.put(EnumTipi.VOLANTE, new EnumTipi[][]{ {EnumTipi.ROCCIA, EnumTipi.ELETTRO},{EnumTipi.LOTTA, EnumTipi.COLEOTTERO, EnumTipi.ERBA},{null} });
		mapTipi.put(EnumTipi.VELENO, new EnumTipi[][]{ {EnumTipi.VELENO, EnumTipi.TERRA, EnumTipi.ROCCIA, EnumTipi.SPETTRO},{EnumTipi.ERBA, EnumTipi.COLEOTTERO},{null} });
		mapTipi.put(EnumTipi.TERRA , new EnumTipi[][]{ {EnumTipi.COLEOTTERO, EnumTipi.ERBA},{EnumTipi.VELENO, EnumTipi.ROCCIA, EnumTipi.FUOCO, EnumTipi.ELETTRO},{EnumTipi.VOLANTE} });
		mapTipi.put(EnumTipi.ROCCIA, new EnumTipi[][]{ {EnumTipi.LOTTA, EnumTipi.TERRA},{EnumTipi.VOLANTE, EnumTipi.COLEOTTERO, EnumTipi.FUOCO, EnumTipi.GHIACCIO},{null} });
		mapTipi.put(EnumTipi.COLEOTTERO, new EnumTipi[][]{ {EnumTipi.LOTTA, EnumTipi.VOLANTE, EnumTipi.SPETTRO, EnumTipi.FUOCO},{EnumTipi.VELENO, EnumTipi.ERBA, EnumTipi.PSICO},{null} });
		mapTipi.put(EnumTipi.SPETTRO, new EnumTipi[][]{ {null},{EnumTipi.SPETTRO},{EnumTipi.NORMALE, EnumTipi.PSICO}});
		mapTipi.put(EnumTipi.FUOCO, new EnumTipi[][]{ {EnumTipi.ROCCIA, EnumTipi.FUOCO, EnumTipi.ACQUA, EnumTipi.DRAGO},{EnumTipi.ERBA, EnumTipi.COLEOTTERO, EnumTipi.GHIACCIO},{null} });
		mapTipi.put(EnumTipi.ACQUA, new EnumTipi[][]{ {EnumTipi.ACQUA, EnumTipi.ERBA, EnumTipi.DRAGO},{EnumTipi.FUOCO, EnumTipi.ROCCIA, EnumTipi.TERRA},{null} });
		mapTipi.put(EnumTipi.ERBA, new EnumTipi[][]{ {EnumTipi.VOLANTE, EnumTipi.VELENO, EnumTipi.COLEOTTERO, EnumTipi.FUOCO, EnumTipi.ERBA, EnumTipi.DRAGO},{EnumTipi.TERRA, EnumTipi.ROCCIA, EnumTipi.ACQUA},{null} });
		mapTipi.put(EnumTipi.ELETTRO, new EnumTipi[][]{ {EnumTipi.ERBA, EnumTipi.DRAGO, EnumTipi.ELETTRO},{EnumTipi.VOLANTE, EnumTipi.ACQUA},{EnumTipi.TERRA} });
		mapTipi.put(EnumTipi.PSICO, new EnumTipi[][]{ {EnumTipi.PSICO},{EnumTipi.VOLANTE, EnumTipi.VELENO},{null} });
		mapTipi.put(EnumTipi.GHIACCIO, new EnumTipi[][]{ {EnumTipi.ACQUA, EnumTipi.GHIACCIO},{EnumTipi.VOLANTE, EnumTipi.TERRA, EnumTipi.ERBA, EnumTipi.DRAGO},{null} });
		mapTipi.put(EnumTipi.DRAGO, new EnumTipi[][]{ {null},{EnumTipi.DRAGO},{null} });
	}
	
	
	//metodi
	
	/**
	 * Recupera i tipi sui quali il tipo dato in input è poco efficace.
	 * @param tipo		un {@link EnumTipi} dato in input.
	 * @return			un array di {@link EnumTipi} sui quali il tipo dato in input è poco efficace.
	 */
	public EnumTipi[] getPocoEff(EnumTipi tipo) {
		return mapTipi.get(tipo)[0];
	}
	
	/**
	 * Recupera i tipi sui quali il tipo dato in input è superefficace.
	 * @param tipo		un {@link EnumTipi} dato in input.
	 * @return			un array di {@link EnumTipi} sui quali il tipo dato in input è superefficace.
	 */
	public EnumTipi[] getSuperEff(EnumTipi tipo) {
		return mapTipi.get(tipo)[1];
	}
	
	/**
	 * Recupera i tipi sui quali il tipo dato in input non è efficace.
	 * @param tipo		un {@link EnumTipi} dato in input.
	 * @return			un array di {@link EnumTipi} sui quali il tipo dato in input non è efficace.
	 */
	public EnumTipi[] getNonEff(EnumTipi tipo) {
		return mapTipi.get(tipo)[2];
	}
}
