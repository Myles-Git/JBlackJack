package model;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Questa classe definisce e costruisce un'istanza di un mazziere con a disposizione un deck.
 */

public class Dealer extends Player{
	
	private static Dealer instance;
	/**
	 * Rappresenta il mazzo di carte in possesso del dealer.
	 */
	private ArrayList<Card> deck;

	/**
	 * Se non esiste una istanza della classe Dealer questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di Dealer.
	 */
	public static Dealer getInstance() {
		if(instance == null) instance = new Dealer();
		return instance;	
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza di Dealer tramite il metodo getIstance.
	 * Una istanza di Dealer viene costruita in questo modo:
	 * Viene creato un ArrayList di Card e viene assegnato al campo deck.
	 * Viene assegnata all' istanza il nome "Dealer".
	 * Viene chiamato il metodo privato populateTheDeck per popolare il deck con le carte e infine le mescola.
	 */
	private Dealer() {		
		deck = new ArrayList<Card>();
		this.name = "Dealer";
		this.populateTheDeck();
	}
	
	/**
	 * Crea tutte le carte necessarie al mazzo assegnandogli un numero identificativo e le aggiunge al deck. Infine mescola le carte.
	 */
	private void populateTheDeck() {
		int id = 0;
		for(Suit suit : Suit.values()) {
			for(Rank rank : Rank.values()) {
				Card card = new Card(suit, rank, id);
				deck.add(card);
				id += 1;
			}
		}
		Collections.shuffle(deck);
	}
	
	/**
	 * Prende la prima carta disponibile dal deck rimuovendola da quest' ultimo e poi la consegna al dealer.
	 */
	protected void dealACard(Dealer dealer){
		Card card = deck.get(0);
		dealer.getHand().add(card);
		deck.remove(0);
	}
	
	/**
	 * Prende la prima carta disponibile dal deck rimuovendola da quest' ultimo e poi la consegna a un giocatore.
	 */
	protected void dealACard(BasicPlayer bp){
		Card card = deck.get(0);
		bp.getHand().add(card);
		deck.remove(0);
	}
	
	@Override
	public void readyForANewGame() {
		hand.clear();
		deck.clear();
		this.populateTheDeck();
	}

	@Override
	public boolean getHitStatus() {
		if(this.getHandValue()<17 && (!(this.getHandValue() > 21))) return true;
		return false;	
	}

}
