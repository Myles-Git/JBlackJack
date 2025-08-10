package model;

/**
 * Questa classe definisce e permette di costruire un' istanza di un giocatore artificiale.
 */
public class BasicPlayer extends Player{
	
	/**
	 * Rappresenta il valore della scommessa.
	 */
	protected int bet;
	/**
	 * Rappresenta il valore dell' avatar scelto.
	 */
	protected int avatarId;

	/**
	 * Costruisce una istanza di BasicPlayer in questo modo:
	 * viene assegnato all' istanza il nome CpuPlayer di default.
	 * viene attribuito un avatar all'istanza basandosi sul metodo private setAutomaticAvatar
	 * viene assegnato un valore per la scommessa basandosi sul metodo privato automaticBet
	 */
	public BasicPlayer() {
		this.name = "Cpu Player";
		this.setAutomaticAvatar();
		this.bet = this.automaticBet();
		
	}

	@Override
	protected void readyForANewGame() {
		this.hand.clear();
		this.bet = this.automaticBet();
		this.win = false;	
	}
	
	@Override
	protected boolean getHitStatus() {
		return this.getHandValue() < 21 ? Math.random() <= 0.50 : false; //se handValue è maggiore di 21 ritorna false altrimenti ritorna il valore di random <= 0.50
	}
	
	/**
	 * Imposta automaticamente un avatar all' istanza di BasicPlayer.
	 */
	private void setAutomaticAvatar() {
		double randomNumber = Math.random();
		if(randomNumber < 0.25) this.avatarId = 1;
		else if(randomNumber >= 0.25 && randomNumber < 0.50) this.avatarId = 2;
		else if(randomNumber >= 0.50 && randomNumber < 0.75) this.avatarId = 3;
		else if(randomNumber >= 0.75) this.avatarId = 4;
	}
	
	/**
	 * Imposta una scommessa randomica tra valore 1 e valore 100 di un giocatore artificiale;
	 */
	private int automaticBet() {
		return (int) (Math.random() * 100) + 1;
	}
	
	/**
	 * Imposta il valore int che rappresenta l' avatar a 0;
	 */
	protected void removeAvatar() {
		this.avatarId = 0;
	}
	
	/**
	 * Ritorna il valore int dell' avatar dell' istanza di BasicPlayer.
	 * @return Il valore int dell' avatar dell' istanza di BasicPlayer.
	 */
	protected int getAvatarId() {
		return this.avatarId;
	}

	/**
	 * Ritorna il valore int della scommessa di un giocatore BasicPlayer.
	 * @return Il valore int della scommessa di un giocatore BasicPlayer.
	 */
	protected int getBet() {
		return this.bet;
	}
	/**
	 * Imposta il nome dell' istanza di BasicPlayer relativamente alla stringa passata in input.
	 * @param name Una stringa che verrà assegnata al nome dell' istanza di BasicPlayer.
	 */
	protected void setName(String name) {
		this.name = name;
	}
	
}
