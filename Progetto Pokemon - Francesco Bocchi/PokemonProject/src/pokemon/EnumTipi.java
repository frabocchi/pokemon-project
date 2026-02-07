package pokemon;

import java.awt.Color;

/**
 * Enumerazione dei tipi prensenti nel gioco.
 * @author Francescco Bocchi
 */
public enum EnumTipi {
	/**tipo normale*/
	NORMALE(Color.decode("#B7B7CE")),
	/**tipo LOTTA*/
	LOTTA(Color.decode("#C22E28")),
	/**tipo VOLANTE*/
	VOLANTE(Color.decode("#A98FF3")),
	/**tipo VELENO*/
	VELENO(Color.decode("#A33EA1")),
	/**tipo TERRA*/
	TERRA(Color.decode("#E2BF65")),
	/**tipo ROCCIA*/
	ROCCIA(Color.decode("#B6A136")),
	/**tipo COLEOTTERO*/
	COLEOTTERO(Color.decode("#A6B91A")),
	/**tipo SPETTRO*/
	SPETTRO(Color.decode("#735797")),
	/**tipo FUOCO*/
	FUOCO(Color.decode("#EE8130")),
	/**tipo ACQUA*/
	ACQUA(Color.decode("#6390F0")),
	/**tipo ERBA*/
	ERBA(Color.decode("#7AC74C")),
	/**tipo ELETTRO*/
	ELETTRO(Color.decode("#F7D02C")),
	/**tipo PSICO*/
	PSICO(Color.decode("#F95587")),
	/**tipo GHIACCIO*/
	GHIACCIO(Color.decode("#96D9D6")),
	/**tipo DRAGO*/
	DRAGO(Color.decode("#6F35FC"));
	
	//campi
	private Color colore;
	
	/**
	 * Costruttore per l'enumerazione EnumTipi.
	 * @param colore	{@link Color} del tipo.
	 */
	EnumTipi(Color colore){
		this.colore = colore;
	}
	
	/**
	 * @return	un {@link Color} che indica il colore associato al tipo.
	 */
	public Color getColoreTipo() {
		return this.colore;
	}
}
