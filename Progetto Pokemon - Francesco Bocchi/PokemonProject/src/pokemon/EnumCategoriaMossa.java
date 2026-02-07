package pokemon;
/**
 * Enumerazione che rappresenta le categorie delle mosse.
 * <br> Le mosse possono essere di 3 categorie (Fisiche, Speciali o di Stato).
 * @author Francesco Bocchi
 */
public enum EnumCategoriaMossa {
	/** Le mosse Fisiche utilizzano le statistiche fisiche per il calcolo del danno.*/
	FISICA,
	
	/** Le mosse Speciali utilizzano le statistiche speciali per il calcolo del danno.*/
	SPECIALE,
	
	/** Le mosse di Stato non fanno danno ma modificano le statistiche di un pokemon.*/
	STATO;
}
