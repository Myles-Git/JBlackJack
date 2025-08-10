package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Questa classe definisce e crea un giocatore gestito da un utente.
 */
public class HumanPlayer extends BasicPlayer implements HumanPlayerInfo{
	
	private static HumanPlayer instance;
	/**
	 * Rappresenta il numero di vittorie.
	 */
	private int wins;
	/**
	 * Rappresenta il numero di sconfitte.
	 */
	private int losses;
	/**
	 * Rappresenta il numero di partite giocate.
	 */
	private int games;
	/**
	 * Rappresenta il livello del giocatore.
	 */
	private int level;
	/**
	 * Rappresenta la volontà di ricevere un' altra carta.
	 */
	private boolean hitStatus;
	/**
	 * Rappresenta i soldi del giocatore.
	 */
	private double money;
	/**
	 * Rappresenta i soldi del giocatore prima che la scommessa venga approvata.
	 */
	private double temporaryMoney;

	/**
	 * Se non esiste una istanza della classe HumanPlayer questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di HumanPlayer.
	 */
	public static HumanPlayer getInstance() {
		if(instance == null) instance = new HumanPlayer();
		return instance;
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza di HumanPlayer tramite il metodo getIstance.
	 * Una istanza di HumanPlayer viene costruita in questo modo:
	 * Viene assegnata all' istanza il nome di default "Player".
	 * Viene assegnato all' istanza un valore di soldi pari a 500.
	 * Viene impostato che i soldi temporanei hanno lo stesso valore dei soldi.
	 * Viene impostato che la scommessa è pari a 0.
	 * Viene impostato a true lo hitStatus che rappresenta la decisione di volere un' altra carta o meno.
	 * Viene impostato a true il fatto che il giocatore sia umano.
	 * Viene impostato a 0 il valore int che si riferisce alla scelta dell' avatar. Non viene assegnato nessun avatar di default.
	 */
	private HumanPlayer() {
		this.name = "Player";
		this.money = 500;
		this.temporaryMoney = this.money;
		this.bet = 0;
		this.hitStatus = true;
		this.isHuman = true;
		this.avatarId = 0;
	}
	
	@Override
	public void readyForANewGame() {
		this.hand.clear();
		this.bet = 0;
		this.win = false;
		this.hitStatus = true;
	}

	@Override
	protected boolean getHitStatus() {
		if(this.getHandValue() >= 21) return false;
		else if(this.hitStatus) return true;
		else return false;
	}
	
	/**
	 * Definisce che HumanPlayer non vuole più carte, cambiando a false il suo hitStatus;
	 */
	protected void stay() {
		this.hitStatus = false;
	}
	
	/**
	 * Incrementa di 10 il valore della scommessa se HumanPlayer ha più soldi di quanto sia il valore la scommessa
	 * e riduce il valore dei soldi temporanei di 10.
	 * Se la scommessa è maggiore dei soldi a disposizione il valore della scommessa non incrementa e non decrementano i soldi temporanei.
	 */
	protected void increaseBet() {
		if(this.money > this.bet) {
			this.bet += 10;
			this.temporaryMoney -= 10;
		}
		else this.bet += 0;//fa andare a vuoto il pulsante non gli fa aggiungere ancora soldi alla puntata
	}
	
	/**
	 * Decrementa di 10 il valore della scommessa se la scommessa che si sta facendo è almeno di valore 20
	 * e aumenta il valore dei soldi temporanei di 10.
	 * Se la scommessa è minore di 20 non decrementa e non incrementano i soldi temporanei.
	 */
	protected void decreaseBet() {
		if(this.bet >= 20) {//la scommessa non può andare a 0
			this.bet -= 10;
			this.temporaryMoney += 10;
		}
		else this.bet -= 0;//fa andare a vuoto il pulsante non gli fa levare ancora soldi alla puntata
	}
	
	/**
	 * Se la scommessa è superiore o uguale al minimo previsto dal gioco(10) e i soldi di HumanPlayer sono maggiori o uguali al valore della scommessa 
	 * viene sottratto il valore della scommessa dai soldi di HumanPlayer e viene ritornato il valore booleano true,
	 * altrimenti viene ritornato il valore booleano false.
	 * @return Il valore booleano true se la scommessa è >= a 10 e i soldi di HumanPlayer sono >= al valore della scommessa, altrimenti ritorna false.
	 */
	protected boolean isBetAccepted() {
		if(this.bet >= 10 && this.money >= this.bet) {
			this.money -= this.bet;
			this.temporaryMoney = this.money;//resetto i temporaryMoney al valore dei money che vengono effettivamente tolti alla fine
			return true;
		}
		else return false;
	}
	
	/**
	 * Imposta il valore int dell' avatar di humanPlayer secondo il valore int passato come parametro,
	 * se il valore del parametro passato non è associato ad alcun avatar allora il valore dell' avatar viene impostato a 0.
	 * @param avatarId Il valore int che indicherà l' avatar scelto.
	 */
	protected void setAvatarId(int avatarId) {
		if(avatarId > 0 && avatarId <= 4)this.avatarId = avatarId;
		else this.avatarId = 0;
	}
	
	/**
	 * Aggiorna il valore dei soldi di HumanPlayer addizionandogli il valore int passato come parametro,
	 * se il valore del parametro è negativo non viene aggiornato nulla.
	 * @param money Il valore double che verrà aggiunto ai soldi di HumanPlayer.
	 */
	protected void updateMoney(double money) {
		if(money >= 0)this.money += money;
	}
	
	/**
	 * Permette di caricare un file profilo utente passandogli il nome del file come parametro.
	 * I dati letti dal file profilo vengono assegnati allo HumanPlayer.
	 * Ritorna il valore booleano true se il file è stato caricato, altrimenti ritorna il valore booleano false.
	 * @param fileToLoad Una stringa che rappresenta il nome del file da caricare.
	 * @return Ritorna il valore booleano true se il file è stato caricato, altrimenti ritorna il valore booleano false.
	 */
	protected boolean loadProfile(String fileToLoad) {
		
	    FileReader fr = null;
	    
	    if(fileToLoad.endsWith(".jbjp")) fileToLoad = fileToLoad.substring(0, fileToLoad.length()-5);
	    
		try {
			fr = new FileReader(fileToLoad + ".jbjp");
			
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
			return false;
		}
	    BufferedReader br = new BufferedReader(fr);

	    ArrayList<String> fileText;
	    fileText = new ArrayList();
		try {
			while (br.ready()) {
			      try {
					fileText.add(br.readLine());
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			 }
		} catch (IOException e1) {
			e1.printStackTrace();
		} 

		this.name = fileText.get(0);
		this.wins = Integer.parseInt(fileText.get(1));
		this.losses = Integer.parseInt(fileText.get(2));
		this.games = Integer.parseInt(fileText.get(3));
		this.level = Integer.parseInt(fileText.get(4));
		this.avatarId = Integer.parseInt(fileText.get(5));
		this.money = Double.parseDouble(fileText.get(6));
		this.temporaryMoney = Double.parseDouble(fileText.get(6));
		
		return true;
	}
	
	/**
	 * Permette di salvare un file profilo utente passandogli il nome del file come parametro.
	 * I dati impostati vengono salvati in un file con estensione .jbjp
	 * Ritorna il valore booleano true se il file è stato salvato, altrimenti ritorna il valore booleano false.
	 * @param fileToSave Una stringa che rappresenta il nome del file che verrà salvato.
	 * @return Ritorna il valore booleano true se il file è stato salvato, altrimenti ritorna il valore booleano false.
	 */
	protected boolean saveProfile(String fileToSave) {
			
		BufferedWriter bw = null;
		
		if(fileToSave.endsWith(".jbjp")) fileToSave = fileToSave.substring(0, fileToSave.length()-5);//se il file termina con .jbjp lo tolgo e poi lo riaggiungo in caricamento
		
		try
		{
			try {
				bw = new BufferedWriter(new FileWriter(fileToSave + ".jbjp"));
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				bw.write(this.name + "\n" 
						 + this.wins + "\n"
						 + this.losses + "\n"
						 + this.games + "\n"
						 + this.level + "\n"
						 + this.avatarId + "\n"
						 + this.money
						);
				return true;
			} catch (IOException e) {
				e.printStackTrace();
				return false;
			}
		}
		
		finally
		{
			try
			{
				if(bw != null) bw.close();
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}

	}
	
	/**
	 * Aggiunge una vittoria al profilo utente caricato.
	 */
	protected void addAVictory() {
		wins += 1;
	}
	
	/**
	 * Aggiunge una sconfitta al profilo utente caricato.
	 */
	public void addALoss() {
		losses += 1;
	}
	
	/**
	 * Incrementa di 1 il valore della partite giocate al profilo utente caricato.
	 */
	public void increaseNumberOfPlayedGames() {
		games += 1;
	}
	
	/**
	 * Fa salire di 1 il valore del livello del profilo utente caricato ogni 10 partite giocate.
	 */
	public void levelUp() {
		if((games % 10) == 0) level += 1; //se non c'è resto alla divisione dei games col 10 allora abbiamo fatto 10 partite in piu e sale il livello del giocatore
	}
	
	/**
	 * Resetta a 0 il valore delle partite giocate dell' istanza di HumanPlayer.
	 */
	public void resetPlayedGames() {
		games = 0;
	}
	
	/**
	 * Resetta a 0 il valore delle vittorie dell' istanza di HumanPlayer.
	 */
	public void resetWins() {
		wins = 0;
	}
	
	/**
	 * Resetta a 0 il valore delle sconfitte dell' istanza di HumanPlayer.
	 */
	public void resetLosses() {
		losses = 0;
	}
	
	/**
	 * Resetta a 0 il valore del livello dell' istanza di HumanPlayer.
	 */
	public void resetLevel() {
		level = 0;
	}
	
	/**
	 * Ritorna il valore int delle vittorie dell' istanza di HumanPlayer.
	 * @return Il valore int delle vittorie dell' istanza di HumanPlayer.
	 */
	@Override
	public int getWins() {
		return wins;
	}
	
	/**
	 * Ritorna il valore int delle sconfitte dell' istanza di HumanPlayer.
	 * @return Il valore int delle sconfitte dell' istanza di HumanPlayer.
	 */
	@Override
	public int getLosses() {
		return losses;
	}
	
	/**
	 * Ritorna il valore int delle partite giocate dell' istanza di HumanPlayer.
	 * @return Il valore int delle partite giocate dell' istanza di HumanPlayer.
	 */
	@Override
	public int getPlayedGames() {
		return games;
	}
	
	/**
	 * Ritorna il valore int del livello dell' istanza di HumanPlayer.
	 * @return Il valore int del livello dell' istanza di HumanPlayer.
	 */
	@Override
	public int getLevel() {
		return level;
	}
	
	/**
	 * Ritorna il valore int relativo all' avatar dell' istanza di HumanPlayer.
	 * @return Il valore int relativo all' avatar dell' istanza di HumanPlayer.
	 */
	@Override
	public int getAvatarId() {
		return this.avatarId;
	}
	
	/**
	 * Ritorna il valore int della scommessa dell' istanza di HumanPlayer.
	 * @return Il valore int della scommessa dell' istanza di HumanPlayer.
	 */
	@Override
	public int getHumanPlayerBet() {
		return this.bet;
	}
	
	/**
	 * Ritorna il valore double dei soldi dell' istanza di HumanPlayer.
	 * @return Il valore double dei soldi dell' istanza di HumanPlayer.
	 */
	@Override
	public double getMoney() {
		return this.money;
	}
	
	/**
	 * Ritorna il valore double dei soldi temporanei dell' istanza di HumanPlayer.
	 * @return Il valore double dei soldi temporanei dell' istanza di HumanPlayer.
	 */
	@Override
	public double getTemporaryMoney() {
		return this.temporaryMoney;
	}
	
	/**
	 * Ritorna il valore string del nome dell' istanza di HumanPlayer.
	 * @return Il valore string del nome dell' istanza di HumanPlayer.
	 */
	@Override
	public String getNickname() {
		return this.name;
	}
	
	/**
	 * Ritorna il valore booleano true se l' istanza di HumanPlayer ha vinto la partita, altrimenti ritorna il valore booleano false;
	 * @return Il valore booleano true se l' istanza di HumanPlayer ha vinto la partita, altrimenti ritorna il valore booleano false;
	 */
	@Override
	public boolean hasWon() {
		return this.win;
	}
	
	/**
	 * Ritorna il valore int della mano dell' istanza di HumanPlayer nel momento in cui viene chiamato questo metodo.
	 * @return Il valore int della mano dell' istanza di HumanPlayer nel momento in cui viene chiamato questo metodo.
	 */ 
	@Override
	public int getHumanPlayerHandValue() {
		return this.getHandValue();
	}
	
}
