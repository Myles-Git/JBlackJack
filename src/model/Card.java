package model;

/**
 * Questa classe definisce e permette di creare una singola carta.
 */
public class Card {
	
	private Suit suit;
	private Rank rank;
	private int id;
	
	/**
	 * Costuttore di Card.
	 * Una istanza di Card viene costruita assegnandogli i valori suit, rank e id.
	 * @param suit Il seme della carta.
	 * @param rank Il tipo della carta.
	 * @param id Il numero identificativo della carta.
	 */
	Card(Suit suit, Rank rank, int id) {
		this.suit=suit;
		this.rank=rank;
		this.id = id;	
	}
	
	/**
	 * Ritorna il tipo dell carta(ad esempio QUEEN, KING, JOLLY, ACE, 2, ecc...).
	 * @return Il tipo della carta.
	 */
	public Rank getRank() {
		return rank;
	}
	
	/**
	 * Ritorna il numero identificativo della carta.
	 * @return Il valore int rappresentante il numero identificativo della carta.
	 */
	public int getId() {
		return id;
	}

}
