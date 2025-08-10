package model;

/**
 * Questa interfaccia è pensata per essere implementata da uno HumanPlayer e permette di ottenere informazioni su di esso.
 */
public interface HumanPlayerInfo {
	
	/**
	 * Permette di ottenere una stringa rappresentante un nickname.
	 * @return Una stringa rappresentante un nickname.
	 */
	String getNickname();
	
	/**
	 * Ritorna il valore int dell' avatar selezionato.
	 * @return Il valore int dell' avatar selezionato.
	 */
	int getAvatarId();
	
	/**
	 * Ritorna il valore int della scommessa.
	 * @return Il valore int della scommessa.
	 */
	int getHumanPlayerBet();
	
	/**
	 * Ritorna il valore double dei soldi a disposizione.
	 * @return Il valore double dei soldi a disposizione.
	 */
	double getMoney();
	
	/**
	 * Ritorna il valore double dei soldi temporanei.
	 * @return Il valore double dei soldi temporanei.
	 */
	double getTemporaryMoney();
	
	/**
	 * Ritorna il valore int del punteggio della mano.
	 * @return Il valore int del punteggio della mano.
	 */
	int getHumanPlayerHandValue();
	
	/**
	 * Ritorna il numero delle vittorie.
	 * @return Il valore int delle vittorie.
	 */
	int getWins();
	
	/**
	 * Ritorna il livello di esperienza.
	 * @return Il valore int del livello di esperienza..
	 */
	int getLevel();
	
	/**
	 * Ritorna il numero delle sconfitte.
	 * @return Il valore int delle sconfitte.
	 */
	int getLosses();
	
	/**
	 * Ritorna il numero delle partite giocate.
	 * @return Il valore int delle partte giocate.
	 */
	int getPlayedGames();
	
	/**
	 * Ritorna se un giocatore ha vinto.
	 * @return Il valore booleano true se il giocatore ha vinto, altrimenti ritorna il valore booleano false.
	 */
	boolean hasWon();
}