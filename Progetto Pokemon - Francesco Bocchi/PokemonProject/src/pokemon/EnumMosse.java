package pokemon;
/**
 * Enumerazione che rappresenta le mosse.
 * <br> Ogni mossa e' caratterizzata da:
 * <br> - tipoMossa: un {@link EnumTipi} tipo della mossa (es. Normale, Erba, Acqua, Fuoco ecc...)
 * <br> - categoria: un {@link EnumCategoriaMossa} categoria della mossa (Fisica, Speciale, Stato)
 * <br> - potenza: la potenza della mossa
 * @author Francesco Bocchi
 */
public enum EnumMosse {
	/** mossa di tipo normale, fisica, potenza 40.*/
	TACKLE(EnumTipi.NORMALE, EnumCategoriaMossa.FISICA, 40),
	/** mossa di tipo normale, stato, modifica statistiche del 20%.*/
	GROWL(EnumTipi.NORMALE, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo normale, stato modifica statistiche del 20%.*/
	GROWTH(EnumTipi.NORMALE, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo normale, fisica, potenza 40.*/
	SCRATCH(EnumTipi.NORMALE, EnumCategoriaMossa.FISICA, 40),
	/** mossa di tipo normale, stato, modifica statistiche del 20%.*/
	TAIL_WHIP(EnumTipi.NORMALE, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo normale, speciale, potenza 80.*/
	TRI_ATTACK(EnumTipi.NORMALE, EnumCategoriaMossa.SPECIALE, 80),
	
	/** mossa di tipo erba, speciale, potenza 20.*/
	ABSORB(EnumTipi.ERBA, EnumCategoriaMossa.SPECIALE, 20),
	/** mossa di tipo erba, stato, modifica statistiche del 25%.*/
	LEECH_SEED(EnumTipi.ERBA, EnumCategoriaMossa.STATO, 25),
	/** mossa di tipo erba, speciale, potenza 40.*/
	MEGA_DRAIN(EnumTipi.ERBA, EnumCategoriaMossa.SPECIALE, 40),
	/** mossa di tipo erba, speciale, potenza 120.*/
	PETAL_DANCE(EnumTipi.ERBA, EnumCategoriaMossa.SPECIALE, 120),
	/** mossa di tipo erba, fisica, potenza 55.*/
	RAZOR_LEAF(EnumTipi.ERBA, EnumCategoriaMossa.FISICA, 55),
	/** mossa di tipo erba, speciale, potenza 120.*/
	SOLAR_BEAM(EnumTipi.ERBA, EnumCategoriaMossa.SPECIALE, 120),
	/** mossa di tipo erba, fisica, potenza 45.*/
	VINE_WHIP(EnumTipi.ERBA, EnumCategoriaMossa.FISICA, 45),
	
	/** mossa di tipo acqua, speciale, potenza 40.*/
	BUBBLE(EnumTipi.ACQUA, EnumCategoriaMossa.SPECIALE, 40),
	/** mossa di tipo acqua, speciale, potenza 65.*/
	BUBBLE_BEAM(EnumTipi.ACQUA, EnumCategoriaMossa.SPECIALE, 65),
	/** mossa di tipo acqua, fisica, potenza 35.*/
	CLAMP(EnumTipi.ACQUA, EnumCategoriaMossa.FISICA, 35),
	/** mossa di tipo acqua, fisica, potenza 100.*/
	CRABHAMMER(EnumTipi.ACQUA, EnumCategoriaMossa.FISICA, 100),
	/** mossa di tipo acqua, speciale, potenza 110.*/
	HYDRO_PUMP(EnumTipi.ACQUA, EnumCategoriaMossa.SPECIALE, 110),
	/** mossa di tipo acqua, speciale, potenza 90.*/
	SURF(EnumTipi.ACQUA, EnumCategoriaMossa.SPECIALE, 90),
	/** mossa di tipo acqua, speciale, potenza 40.*/
	WATER_GUN(EnumTipi.ACQUA, EnumCategoriaMossa.SPECIALE, 40),
	/** mossa di tipo acqua, fisica, potenza 80.*/
	WATERFALL(EnumTipi.ACQUA, EnumCategoriaMossa.FISICA, 80),
	/** mossa di tipo acqua, stato, modifica statistiche del 20%.*/
	WITHDRAW(EnumTipi.ACQUA, EnumCategoriaMossa.STATO, 20),
	
	/** mossa di tipo fuoco, speciale, potenza 40.*/
	EMBER(EnumTipi.FUOCO, EnumCategoriaMossa.SPECIALE, 40),
	/** mossa di tipo fuoco, speciale, potenza 110.*/
	FIRE_BLAST(EnumTipi.FUOCO, EnumCategoriaMossa.SPECIALE, 110),
	/** mossa di tipo fuoco, fisica, potenza 75.*/
	FIRE_PUNCH(EnumTipi.FUOCO, EnumCategoriaMossa.FISICA, 75),
	/** mossa di tipo fuoco, speciale, potenza 35.*/
	FIRE_SPIN(EnumTipi.FUOCO, EnumCategoriaMossa.SPECIALE, 35),
	/** mossa di tipo fuoco, speciale, potenza 90.*/
	FLAMETHROWER(EnumTipi.FUOCO, EnumCategoriaMossa.SPECIALE, 90),
	/** mossa di tipo fuoco, speciale, potenza 95.*/
	HEAT_WAVE(EnumTipi.FUOCO, EnumCategoriaMossa.SPECIALE, 95),
	
	/** mossa di tipo drago, stato, potenza 20.*/
	DRAGON_DANCE(EnumTipi.DRAGO, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo drago, speciale, potenza 60.*/
	DRAGON_BREATH(EnumTipi.DRAGO, EnumCategoriaMossa.SPECIALE, 60),
	/** mossa di tipo drago, fisica, potenza 80.*/
	DRAGON_CLAW(EnumTipi.DRAGO, EnumCategoriaMossa.FISICA, 80),
	
	/** mossa di tipo elettro, speciale, potenza 110.*/
	THUNDER(EnumTipi.ELETTRO, EnumCategoriaMossa.SPECIALE, 110),
	/** mossa di tipo elettro, fisica, potenza 75.*/
	THUNDER_PUNCH(EnumTipi.ELETTRO, EnumCategoriaMossa.FISICA, 75),
	/** mossa di tipo elettro, speciale, potenza 40.*/
	THUNDER_SCHOCK(EnumTipi.ELETTRO, EnumCategoriaMossa.SPECIALE, 40),
	/** mossa di tipo elettro, speciale, potenza 90.*/
	THUNDERBOLT(EnumTipi.ELETTRO, EnumCategoriaMossa.SPECIALE, 90),
	
	/** mossa di tipo ghiaccio, speciale, potenza 65.*/
	AURORA_BEAM(EnumTipi.GHIACCIO, EnumCategoriaMossa.SPECIALE, 65),
	/** mossa di tipo ghiaccio, speciale, potenza 110.*/
	BLIZZARD(EnumTipi.GHIACCIO, EnumCategoriaMossa.SPECIALE, 110),
	/** mossa di tipo ghiaccio, speciale, potenza 90.*/
	ICE_BEAM(EnumTipi.GHIACCIO, EnumCategoriaMossa.SPECIALE, 90),
	/** mossa di tipo ghiaccio, fisica, potenza 75.*/
	ICE_PUNCH(EnumTipi.ELETTRO, EnumCategoriaMossa.FISICA, 75),
	
	/** mossa di tipo lotta, fisica, potenza 60.*/
	ROLLING_KICK(EnumTipi.LOTTA, EnumCategoriaMossa.FISICA, 60),
	/** mossa di tipo lotta, fisica, potenza 50.*/
	KARATE_CHOP(EnumTipi.LOTTA, EnumCategoriaMossa.FISICA, 50),
	/** mossa di tipo lotta, fisica, potenza 130.*/
	HIGH_JUMP_KICK(EnumTipi.LOTTA, EnumCategoriaMossa.FISICA, 130),
	
	/** mossa di tipo volante, fisica, potenza 35.*/
	PECK(EnumTipi.VOLANTE, EnumCategoriaMossa.FISICA, 35),
	/** mossa di tipo volante, fisica, potenza 80.*/
	DRILL_PECK(EnumTipi.VOLANTE, EnumCategoriaMossa.FISICA, 80),
	/** mossa di tipo volante, fisica, potenza 140.*/
	SKY_ATTACK(EnumTipi.VOLANTE, EnumCategoriaMossa.FISICA, 140),
	
	/** mossa di tipo psico, speciale, potenza 50.*/
	CONFUSION(EnumTipi.PSICO, EnumCategoriaMossa.SPECIALE, 50),
	/** mossa di tipo psico, speciale, potenza 90.*/
	PSYCHIC(EnumTipi.PSICO, EnumCategoriaMossa.SPECIALE, 90),
	/** mossa di tipo psico, speciale, potenza 65.*/
	PSYBEAM(EnumTipi.PSICO, EnumCategoriaMossa.SPECIALE, 65),
	/** mossa di tipo psico, stato, modifica statistiche del 30%.*/
	AGILITY(EnumTipi.PSICO, EnumCategoriaMossa.STATO, 30),
	/** mossa di tipo psico, stato, modifica statistiche del 20%.*/
	AMNESIE(EnumTipi.PSICO, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo psico, stato, modifica statistiche del 25%.*/
	MEDITATE(EnumTipi.PSICO, EnumCategoriaMossa.STATO, 25),
	/** mossa di tipo psico, stato, modifica statistiche del 20%.*/
	BARRIER(EnumTipi.PSICO, EnumCategoriaMossa.STATO, 20),
	
	/** mossa di tipo veleno, stato, modifica statistiche del 20%.*/
	ACID_ARMOR(EnumTipi.VELENO, EnumCategoriaMossa.STATO, 20),
	/** mossa di tipo veleno, fisica, potenza 35.*/
	POISON_STING(EnumTipi.VELENO, EnumCategoriaMossa.FISICA, 35),
	/** mossa di tipo veleno, speciale, potenza 65.*/
	SLUDGE(EnumTipi.VELENO, EnumCategoriaMossa.SPECIALE, 65),
	
	/** mossa di tipo coleottero, fisica, potenza 25.*/
	TWINEEDLE(EnumTipi.COLEOTTERO, EnumCategoriaMossa.FISICA, 25),
	/** mossa di tipo coleottero, stato, modifica statistiche del 35%.*/
	STRING_SHOT(EnumTipi.COLEOTTERO, EnumCategoriaMossa.STATO, 35),
	/** mossa di tipo coleottero, stato, modifica statistiche del 35%.*/
	LEECH_LIFE(EnumTipi.COLEOTTERO, EnumCategoriaMossa.STATO, 35),
	
	/** mossa di tipo terra, fisica, potenza 65.*/
	BONE_CLUB(EnumTipi.TERRA, EnumCategoriaMossa.FISICA, 65),
	/** mossa di tipo terra, fisica, potenza 100.*/
	EARTHQUAKE(EnumTipi.TERRA, EnumCategoriaMossa.FISICA, 100),
	
	/** mossa di tipo roccia, fisica, potenza 75.*/
	ROCK_SLIDE(EnumTipi.ROCCIA, EnumCategoriaMossa.FISICA, 75),
	/** mossa di tipo roccia, fisica, potenza 50.*/
	ROCK_THROW(EnumTipi.ROCCIA, EnumCategoriaMossa.FISICA, 50),
	/** mossa di tipo roccia, speciale, potenza 60.*/
	ANCIENT_POWER(EnumTipi.ROCCIA, EnumCategoriaMossa.SPECIALE, 60),
	
	/** mossa di tipo spettro, fisica, potenza 30.*/
	LICK(EnumTipi.SPETTRO, EnumCategoriaMossa.FISICA, 30),
	/** mossa di tipo spettro, fisica, potenza 70.*/
	SHADOW_CLAW(EnumTipi.SPETTRO, EnumCategoriaMossa.FISICA, 70),
	/** mossa di tipo spettro, speciale, potenza 80.*/
	SHADOW_BALL(EnumTipi.SPETTRO, EnumCategoriaMossa.SPECIALE, 80);
	
	//campi
	private EnumTipi tipoMossa;
	private EnumCategoriaMossa categoria;
	private int potenza;
	
	
	//costruttore
	/**
	 * Costruttore per l'enumerazione EnumMosse.
	 *
	 * @param tipoMossa		un {@link EnumTipi} che indica il tipo di mossa.
	 * @param categoria		un {@link EnumCategoria} che indica la categoria della mossa (Fisica, Speciale, Stato).
	 * @param potenza		un {@link int} che indica la potenza della mossa.
	 */
	EnumMosse(EnumTipi tipoMossa, EnumCategoriaMossa categoria, int potenza) {
		this.tipoMossa = tipoMossa;
		this.categoria = categoria;
		this.potenza = potenza;
	}

	
	//metodi
	
	/**
	 * Restituisce il tipo di mossa.
	 * @return	un {@link EnumTipi} che indica il tipo della mossa.
	 */
	public EnumTipi getTipoMossa() {
		return this.tipoMossa;
	}
	
	/**
	 * Restituisce la categoria della mossa.
	 * @return	un {@link EnumCategoriaMossa} che indica la categoria della mossa
	 */
	public EnumCategoriaMossa getCategoriaMossa(){
		return this.categoria;
	}
	
	/**
	 * Restituisce la potenza della mossa.
	 * @return	un {@link int} che indica la potenza della mossa.
	 */
	public int getPotenza() {
		return this.potenza;
	}
	
	/**
	 * Elimina il carattere "_" e trasforma in {@link String}.
	 * @return	un {@link String}.
	 */
	@Override
	public String toString() {
		String[] nome = this.name().split("_");
		String s="";
		for(int i=0; i<nome.length; i++) {
			s= s+nome[i]+" ";
		}
		return s;
	}
}
