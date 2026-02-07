package pokemon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/**
 * Questa classe rappresenta una mappa delle mosse.
 * <br> Utilizza un {@link java.util.HashMap} per memorizzare coppie chiave-valore,
 * dove la chiave è un {@link EnumMosse} (che è il nome della mossa)
 * e il valore è un'istanza di {@link Mossa}.
 * @author Francesco Bocchi
 */
public class MapMosse {
	//campi
	private HashMap<EnumMosse, Mossa> mapMosse = new HashMap<EnumMosse, Mossa>();
	
	
	//costruttore
	/**
	 * Costruttore, popola la mappa con un {@link EnumTipi} come chiave
	 * e un istanza di {@link Mossa} come valore.
	 */
	public MapMosse() {
		//normali
		mapMosse.put(EnumMosse.GROWL, new Mossa(EnumMosse.GROWL, new EnumStats[]{EnumStats.SPA, EnumStats.SPD}, new EnumStats[]{null}));
		mapMosse.put(EnumMosse.GROWTH, new Mossa(EnumMosse.GROWTH, new EnumStats[]{null}, new EnumStats[]{EnumStats.ATK}));
		mapMosse.put(EnumMosse.TAIL_WHIP, new Mossa(EnumMosse.TAIL_WHIP, new EnumStats[]{null}, new EnumStats[]{EnumStats.DEF}));
		mapMosse.put(EnumMosse.TACKLE, new Mossa(EnumMosse.TACKLE));
		mapMosse.put(EnumMosse.SCRATCH, new Mossa(EnumMosse.SCRATCH));
		mapMosse.put(EnumMosse.TRI_ATTACK, new Mossa(EnumMosse.TRI_ATTACK));
		//fuoco
		mapMosse.put(EnumMosse.EMBER, new Mossa(EnumMosse.EMBER));
		mapMosse.put(EnumMosse.FIRE_BLAST, new Mossa(EnumMosse.FIRE_BLAST));
		mapMosse.put(EnumMosse.FIRE_PUNCH, new Mossa(EnumMosse.FIRE_PUNCH));
		mapMosse.put(EnumMosse.FIRE_SPIN, new Mossa(EnumMosse.FIRE_SPIN));
		mapMosse.put(EnumMosse.FLAMETHROWER, new Mossa(EnumMosse.FLAMETHROWER));
		mapMosse.put(EnumMosse.HEAT_WAVE, new Mossa(EnumMosse.HEAT_WAVE));
		//acqua
		mapMosse.put(EnumMosse.BUBBLE, new Mossa(EnumMosse.BUBBLE));
		mapMosse.put(EnumMosse.BUBBLE_BEAM, new Mossa(EnumMosse.BUBBLE_BEAM));
		mapMosse.put(EnumMosse.CLAMP, new Mossa(EnumMosse.CLAMP));
		mapMosse.put(EnumMosse.CRABHAMMER, new Mossa(EnumMosse.CRABHAMMER));
		mapMosse.put(EnumMosse.HYDRO_PUMP, new Mossa(EnumMosse.HYDRO_PUMP));
		mapMosse.put(EnumMosse.SURF, new Mossa(EnumMosse.SURF));
		mapMosse.put(EnumMosse.WATER_GUN, new Mossa(EnumMosse.WATER_GUN));
		mapMosse.put(EnumMosse.WATERFALL, new Mossa(EnumMosse.WATERFALL));
		mapMosse.put(EnumMosse.WITHDRAW, new Mossa(EnumMosse.WITHDRAW ,new EnumStats[]{EnumStats.DEF}, new EnumStats[]{null}));
		//erba
		mapMosse.put(EnumMosse.ABSORB, new Mossa(EnumMosse.ABSORB));
		mapMosse.put(EnumMosse.LEECH_SEED, new Mossa(EnumMosse.LEECH_SEED, new EnumStats[]{EnumStats.PS}, new EnumStats[]{EnumStats.PS}));
		mapMosse.put(EnumMosse.MEGA_DRAIN, new Mossa(EnumMosse.MEGA_DRAIN));
		mapMosse.put(EnumMosse.PETAL_DANCE, new Mossa(EnumMosse.PETAL_DANCE));
		mapMosse.put(EnumMosse.RAZOR_LEAF, new Mossa(EnumMosse.RAZOR_LEAF));
		mapMosse.put(EnumMosse.SOLAR_BEAM, new Mossa(EnumMosse.SOLAR_BEAM));
		mapMosse.put(EnumMosse.VINE_WHIP, new Mossa(EnumMosse.VINE_WHIP));
		//drago
		mapMosse.put(EnumMosse.DRAGON_DANCE, new Mossa(EnumMosse.DRAGON_DANCE ,new EnumStats[]{EnumStats.ATK, EnumStats.SPE}, new EnumStats[]{null}));
		mapMosse.put(EnumMosse.DRAGON_BREATH, new Mossa(EnumMosse.DRAGON_BREATH));
		mapMosse.put(EnumMosse.DRAGON_CLAW, new Mossa(EnumMosse.DRAGON_CLAW));
		//elettro
		mapMosse.put(EnumMosse.THUNDER, new Mossa(EnumMosse.THUNDER));
		mapMosse.put(EnumMosse.THUNDER_PUNCH, new Mossa(EnumMosse.THUNDER_PUNCH));
		mapMosse.put(EnumMosse.THUNDER_SCHOCK, new Mossa(EnumMosse.THUNDER_SCHOCK));
		mapMosse.put(EnumMosse.THUNDERBOLT, new Mossa(EnumMosse.THUNDERBOLT));
		//ghiaccio
		mapMosse.put(EnumMosse.AURORA_BEAM, new Mossa(EnumMosse.AURORA_BEAM));
		mapMosse.put(EnumMosse.ICE_BEAM, new Mossa(EnumMosse.ICE_BEAM));
		mapMosse.put(EnumMosse.ICE_PUNCH, new Mossa(EnumMosse.ICE_PUNCH));
		mapMosse.put(EnumMosse.BLIZZARD, new Mossa(EnumMosse.BLIZZARD));
		//lotta
		mapMosse.put(EnumMosse.HIGH_JUMP_KICK, new Mossa(EnumMosse.HIGH_JUMP_KICK));
		mapMosse.put(EnumMosse.ROLLING_KICK, new Mossa(EnumMosse.ROLLING_KICK));
		mapMosse.put(EnumMosse.KARATE_CHOP, new Mossa(EnumMosse.KARATE_CHOP));
		//volante
		mapMosse.put(EnumMosse.PECK, new Mossa(EnumMosse.PECK));
		mapMosse.put(EnumMosse.DRILL_PECK, new Mossa(EnumMosse.DRILL_PECK));
		mapMosse.put(EnumMosse.SKY_ATTACK, new Mossa(EnumMosse.SKY_ATTACK));
		//psico
		mapMosse.put(EnumMosse.CONFUSION, new Mossa(EnumMosse.CONFUSION));
		mapMosse.put(EnumMosse.PSYBEAM, new Mossa(EnumMosse.PSYBEAM));
		mapMosse.put(EnumMosse.PSYCHIC, new Mossa(EnumMosse.PSYCHIC));
		mapMosse.put(EnumMosse.BARRIER, new Mossa(EnumMosse.BARRIER ,new EnumStats[]{EnumStats.DEF}, new EnumStats[]{null}));
		mapMosse.put(EnumMosse.MEDITATE, new Mossa(EnumMosse.MEDITATE ,new EnumStats[]{EnumStats.ATK}, new EnumStats[]{null}));
		mapMosse.put(EnumMosse.AGILITY, new Mossa(EnumMosse.AGILITY ,new EnumStats[]{EnumStats.SPE}, new EnumStats[]{null}));
		mapMosse.put(EnumMosse.AMNESIE, new Mossa(EnumMosse.AMNESIE ,new EnumStats[]{EnumStats.SPD}, new EnumStats[]{null}));
		//veleno
		mapMosse.put(EnumMosse.SLUDGE, new Mossa(EnumMosse.SLUDGE));
		mapMosse.put(EnumMosse.POISON_STING, new Mossa(EnumMosse.POISON_STING));
		mapMosse.put(EnumMosse.ACID_ARMOR, new Mossa(EnumMosse.ACID_ARMOR ,new EnumStats[]{EnumStats.DEF}, new EnumStats[]{null}));
		//coleottero
		mapMosse.put(EnumMosse.TWINEEDLE, new Mossa(EnumMosse.TWINEEDLE));
		mapMosse.put(EnumMosse.STRING_SHOT, new Mossa(EnumMosse.STRING_SHOT ,new EnumStats[]{null}, new EnumStats[]{EnumStats.SPE}));
		mapMosse.put(EnumMosse.LEECH_LIFE, new Mossa(EnumMosse.LEECH_LIFE ,new EnumStats[]{EnumStats.PS}, new EnumStats[]{EnumStats.PS}));
		//terra
		mapMosse.put(EnumMosse.BONE_CLUB, new Mossa(EnumMosse.BONE_CLUB));
		mapMosse.put(EnumMosse.EARTHQUAKE, new Mossa(EnumMosse.EARTHQUAKE));
		//roccia
		mapMosse.put(EnumMosse.ROCK_SLIDE, new Mossa(EnumMosse.ROCK_SLIDE));
		mapMosse.put(EnumMosse.ROCK_THROW, new Mossa(EnumMosse.ROCK_THROW));
		mapMosse.put(EnumMosse.ANCIENT_POWER, new Mossa(EnumMosse.ANCIENT_POWER));
		//spettro
		mapMosse.put(EnumMosse.LICK, new Mossa(EnumMosse.LICK));
		mapMosse.put(EnumMosse.SHADOW_BALL, new Mossa(EnumMosse.SHADOW_BALL));
		mapMosse.put(EnumMosse.SHADOW_CLAW, new Mossa(EnumMosse.SHADOW_CLAW));
	}
	
	
	//metodi
	
	/**
	 * Recupera l'istanza di mossa associata al nomeMossa dato in input
	 * @param nomeMossa		un {@link EnumMosse} che indica il nome della Mossa
	 * @return				ritorna un oggetto {@link Mossa}
	 */
	public Mossa getMossa(EnumMosse nomeMossa) {
		return mapMosse.get(nomeMossa);
	}
	
	/**
	 * Restituisce un arrayList di tutte le mosse del tipo dato in input
	 * @param tipo		un {@link EnumTipi} che indica il tipo di mosse
	 * @return			ritorna un arrayList di {@link EnumMosse}
	 */
	public ArrayList<EnumMosse> getMosseDelTipo(EnumTipi tipo) {
		Set<EnumMosse> insiemeMosse = mapMosse.keySet();
		Iterator<EnumMosse> iter = insiemeMosse.iterator();
		ArrayList<EnumMosse> mosseDelTipo = new ArrayList<EnumMosse>();
		while(iter.hasNext())
		{
			EnumMosse mossa = iter.next();
			if (mossa.getTipoMossa() == tipo)
			{
				mosseDelTipo.add(mossa);
			}
		}
		return mosseDelTipo;
	}
}
