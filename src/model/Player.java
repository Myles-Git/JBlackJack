package model;

import java.util.ArrayList;

/**
 * Questa classe definisce un' entità che può prendere parte al gioco.
 */
public abstract class Player{
	
	/**
	 * Rappresenta il nome.
	 */
	protected String name;
	/**
	 * Rappresenta la mano con un acollezione di carte.
	 */
	protected ArrayList <Card> hand;
	/**
	 * Definisce se è un giocatore gestito da un utente.
	 */
	protected boolean isHuman;
	/**
	 * Definisce se l' istanza ha vinto.
	 */
	protected boolean win;
	
	/**
	 * Costruttore di Player.
	 * Viene creato un ArrayList di Card e viene assegnato al campo hand.
	 */
	public Player() {
		hand = new ArrayList<Card>();
	}
	
	/**
	 * Ritorna il valore booleano true se il giocatore o il dealer vogliono ricevere un' altra carta, altrimenti ritorna il valore booleano false.
	 * @return Il valore booleano true se il giocatore o il dealer vogliono ricevere un' altra carta, altrimenti ritorna il valore booleano false.
	 */
	protected abstract boolean getHitStatus();
	
	/**
	 * Reimposta i dati del giocatore o del dealer preparandolo per una nuova partita.
	 */
	protected abstract void readyForANewGame();
	
	/**
	 * Calcola il valore del punteggio della mano del giocatore o del dealer nel momento in cui viene chiamato questo metodo.
	 * @return Il valore del punteggio della mano del giocatore o del dealer nel momento in cui viene chiamato questo metodo.
	 */
	protected int getHandValue(){
		int handValue = 0;
		for(Card c : this.hand) {
			if(c.getRank().equals(Rank.ACE)) {
				if((handValue + 11) <= 21) handValue += 11;
				else handValue += 1;
			}
			else handValue += c.getRank().getValue();
		}
		return handValue;
	}
	
	/**
	 * Definisce il giocatore o il dealer come vincitore.
	 */
	protected void win() {
		this.win = true;
	}
	
	/**
	 * Ritorna il valore booleano true se il giocatore è umano, se è un giocatore artificiale o il dealer ritorna il valore booleano false.
	 * @return Il valore booleano true se il giocatore è umano, se è un giocatore artificiale o il dealer ritorna il valore booleano false.
	 */
	protected boolean isHuman() {
		return this.isHuman;
	}
	
	/**
	 * Ritorna la stringa che rappresenta il nome del giocatore o del dealer.
	 * @return La stringa che rappresenta il nome del giocatore o del dealer.
	 */
	protected String getPlayerName() {
		return this.name;
	}

	/**
	 * Ritorna un ArrayList di Card che rappresenta la mano di un giocatore o del dealer.
	 * @return Un ArrayList di Card che rappresenta la mano di un giocatore o del dealer.
	 */
	protected ArrayList<Card> getHand(){
		return this.hand;
	}
	
}
