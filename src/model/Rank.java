package model;

/**
 * Questa enum definisce le varie tipologie delle quali una carta può essere e assegna una valore di punteggio ad ogni tipologia.
 */
public enum Rank {
	
	ACE(11),
	TWO(2),
	THREE(3),
	FOUR(4),
	FIVE(5),
	SIX(6),
	SEVEN(7),
	EIGHT(8),
	NINE(9),
	TEN(10),
	JACK(10),
	QUEEN(10),
	KING(10);
	
	/**
	 * Il valore int che rappresenta quanti punti vale una carta.
	 */
	private int value;
	
	/**
	 * Costruttore privato di Rank.
	 * Viene assegnato un punteggio ad ogni tipologia.
	 * @param value Il valore int che rappresenta quanti punti vale una carta.
	 */
	Rank(int value){
		this.value = value;
	}
	
	/**
	 * Ritorna quanti punti vale una tipologia di carta.
	 * @return Il valore int relativo ai punti che vale una tipologia di carta.
	 */
	protected int getValue() {
		return value;
	}
	
}
