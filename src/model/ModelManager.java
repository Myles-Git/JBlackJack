package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Questa classe definisce un manager per gestire la logica del gioco e le istanze di Dealer, BasicPlayer e HumanPlayer.
 * Rende disponibili metodi e informazioni necessari alla gestione di tutto il gioco.
 * Usa il pattern Observer per notificare gli osservatori che sono stati eseguiti alcuni metodi.
 */

@SuppressWarnings("deprecation")
public class ModelManager extends Observable implements Iterable<BasicPlayer>{
	
	private static ModelManager instance;
	/**
	 * Rappresenta la lista degli attuali giocatori.
	 */
	private ArrayList<BasicPlayer> players;
	/**
	 * Rappresenta un' istanza di Dealer.
	 */
	private Dealer dealer;
	/**
	 * Rappresenta un' istanza di HumanPlayer.
	 */
	private HumanPlayer humanPlayer;
	/**
	 * Rappresenta un' istanza di BasicPlayer.
	 */
	private BasicPlayer computerPlayerOne;
	/**
	 * Rappresenta un' istanza di BasicPlayer.
	 */
	private BasicPlayer computerPlayerTwo;
	/**
	 * Rappresenta un' istanza di BasicPlayer.
	 */
	private BasicPlayer computerPlayerThree;
	/**
	 * Fornisce delle informazioni riguardanti humanPlayer.
	 */
	public HumanPlayerInfo humanPlayerInfo;
	/**
	 * Definisce se un apartita è in corso.
	 */
	private boolean gameIsRunning;
	/**
	 * Definicse il numero dei giocatori.
	 */
	private int numberOfPlayers;
	/**
	 * Definicse se è caricato un profilo utente diverso da quello di default.
	 */
	private boolean profileLoaded;
	/**
	 * Rappresenta i risultati di una partita.
	 */
	private String results;
	/**
	 * Definisce se una partita è terminata.
	 */
	private boolean gameIsOver;
	/**
	 * Definisce il valore totale dei soldi che si riceveranno in caso di vittoria.
	 */
	private int totalJackpot;

	/**
	 * Se non esiste una istanza della classe ModelManager questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza del ModelManager.
	 */
	public static ModelManager getInstance() {
		if(instance == null) instance = new ModelManager();
		return instance;
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza del ModelManager tramite il metodo getIstance.
	 * Una istanza del ModelManager viene costruita in questo modo:
	 * Viene creato un ArrayList di BasicPlayer e viene assegnato al campo players.
	 * Viene creata un' unica istanza di HumanPlayer e viene assegnata al campo humanPlayer.
	 * Viene creata un' unica istanza di Dealer.
	 * Viene assegnata all' istanza di HumanPlayer l' interfaccia HumanPlayerInfo.
	 * Viene impostato per default a 1 il numero di giocatori.
	 */
	private ModelManager() {		
		players = new ArrayList<BasicPlayer>();
		humanPlayer = HumanPlayer.getInstance();
		dealer = Dealer.getInstance();
		humanPlayerInfo = humanPlayer;
		numberOfPlayers = 1;
	}
	
	/**
	 * Crea le istanze dei giocatori in base al valore del campo numberOfPlayers,
	 * gli assegna un nome se sono giocatori artificiali, e infine li aggiunge alla lista degli attuali giocatori.
	 */
	public void createPlayers() { 
		
		switch(numberOfPlayers) 
		{	
			case 1:
				if(!players.contains(humanPlayer))players.add(humanPlayer);
				break;
			case 2:
				if(!players.contains(humanPlayer))players.add(humanPlayer);
				computerPlayerOne = new BasicPlayer();
				computerPlayerOne.setName("CPU1");
				players.add(computerPlayerOne);
				break;
			case 3:	
				if(!players.contains(humanPlayer))players.add(humanPlayer);
				computerPlayerOne = new BasicPlayer();
				computerPlayerOne.setName("CPU1");
				computerPlayerTwo = new BasicPlayer();
				computerPlayerTwo.setName("CPU2");
				players.add(computerPlayerOne);
				players.add(computerPlayerTwo);
				break;
			case 4:
				if(!players.contains(humanPlayer))players.add(humanPlayer);
				computerPlayerOne =  new BasicPlayer();
				computerPlayerOne.setName("CPU1");
				computerPlayerTwo = new BasicPlayer();
				computerPlayerTwo.setName("CPU2");
				computerPlayerThree = new BasicPlayer();
				computerPlayerThree.setName("CPU3");			
				players.add(computerPlayerOne);
				players.add(computerPlayerTwo);
				players.add(computerPlayerThree);
				break;
		}
		
	}
	
	/**
	 * Fa prendere una carta dal mazzo al dealer e poi assegna quella carta al giocatore indicato come parametro.
	 * Infine notifica gli osservatori che è stata consegnata una carta e gli comunica il nome dell' istanza a cui è stata consegnata.
	 * @param player Il giocatore di tipo BasicPlayer a cui viene consegnata la carta.
	 */
	public void dealCard(BasicPlayer player){
		dealer.dealACard(player);
		setChanged();
		notifyObservers(player.getPlayerName());
	}
	
	/**
	 * Fa prendere una carta dal mazzo al dealer e poi assegna quella carta al dealer stesso.
	 * Infine notifica gli osservatori che è stata consegnata una carta e gli comunica il nome dell' istanza a cui è stata consegnata.
	 */
	public void dealACardToDealer(){
		dealer.dealACard(dealer);
		setChanged();
		notifyObservers(dealer.getPlayerName());
	}
	
	/**
	 * Per ogni giocatore presente nella lista degli attuali giocatori, viene presa una carta dal mazzo e consegnata al giocatore.
	 * Tra una consegna e l' altra viene fatto passare un lasso di tempo.
	 * Usa il metodo dealCard che notificherà gli osservatori di ogni carta ricevuta;
	 */
	public void dealACardToAllPlayers() {
		for(BasicPlayer bp : players) {
			this.dealCard(bp);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
		}
	}
	
	/**
	 * Aggiunge una carta alla mano del dealer fino a quando la mano deal dealer vale 17 o più di 17.
	 */
	public void dealerS17() {
		while(dealer.getHitStatus()) {
			this.dealACardToDealer();
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
		}
	}
	
	/**
	 * Reimposta i parametri del gioco e dei giocatori per una nuova partita.
	 */
	public void newGame() {
		gameIsOver = false;
		results = null;
		totalJackpot = 0;
		dealer.readyForANewGame();
		for(BasicPlayer bp : players) {
			bp.readyForANewGame();
		}
	}

	/**
	 * Rimuove tutti i giocatori artificiali dalla lista dei giocatori. Accessibile solo se il gioco è terminato.
	 */
	public void removeComputerPlayers() {
		if(this.gameIsOver) {
			Iterator<BasicPlayer> iterator = this.iterator();
			while(iterator.hasNext()) {
				BasicPlayer bp = iterator.next(); 
				if(!bp.isHuman) {
					bp.removeAvatar();
					iterator.remove();	
				}
			}
		}
		
	}
	
	/**
	 * Fornisce un Iterator per iterare sulla lista dei giocatori
	 */
	@Override
	public Iterator<BasicPlayer> iterator() {
		return players.iterator();
	}
	
	/**
	 * Aggiunge tutte le puntate dei giocatori attuali al jackpot totale della partita.
	 */
	public void determinateJackPot() {
		for(BasicPlayer bp : players) totalJackpot += bp.getBet();
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile dei giocatori
	 * @return Una lista soltanto per la lettura degli attuali giocatori della partita.
	 */
	public List<BasicPlayer> getPlayers() {
		return Collections.unmodifiableList(players);
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di HumanPlayer.
	 * @return Una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di HumanPlayer.
	 */
	public List<Card> getHumanPlayerListOfCards(){
		return Collections.unmodifiableList(humanPlayer.getHand());
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di Dealer.
	 * @return Una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di Dealer.
	 */
	public List<Card> getDealerListOfCards(){
		return Collections.unmodifiableList(dealer.getHand());
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza computerPlayerOne.
	 * Se non è stata creata un' istanza computerPlayerOne ritorna una lista vuota.
	 * @return Una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di computerPlayerOne. Se non è stata creata un' istanza computerPlayerOne ritorna una lista vuota.
	 */
	public List<Card> getCpuOneListOfCards(){
		if(computerPlayerOne == null) return Collections.emptyList();
		return Collections.unmodifiableList(computerPlayerOne.getHand());	
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza computerPlayerTwo.
	 * Se non è stata creata un' istanza computerPlayerTwo ritorna una lista vuota.
	 * @return Una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di computerPlayerTwo. Se non è stata creata un' istanza computerPlayerTwo ritorna una lista vuota.
	 */
	public List<Card> getCpuTwoListOfCards(){
		if(computerPlayerTwo == null) return Collections.emptyList();
		return Collections.unmodifiableList(computerPlayerTwo.getHand());
	}
	
	/**
	 * Ritorna una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza computerPlayerThree.
	 * Se non è stata creata un' istanza computerPlayerThree ritorna una lista vuota.
	 * @return Una lista soltanto leggibile e non modificabile delle carte presenti nella mano dell' istanza di computerPlayerThree. Se non è stata creata un' istanza computerPlayerThree ritorna una lista vuota.
	 */
	public List<Card> getCpuThreeListOfCards(){
		if(computerPlayerThree == null) return Collections.emptyList();
		return Collections.unmodifiableList(computerPlayerThree.getHand());
	}
	
	/**
	 * Se computerPlayerOne è presente in questa partita allora viene restituito il valore int che rappresenta l' avatar scelto da computerPlayerOne.
	 * @return Il numero dell' avatar scelto da computerPlayerOne, se computerPlayerOne non esiste in questa partita ritorna 0;
	 */
	public int getComputerPlayerOneAvatarId() {
		if(computerPlayerOne != null) return computerPlayerOne.getAvatarId();
		else return 0;
	}
	
	/**
	 * Se computerPlayerTwo è presente in questa partita allora viene restituito il valore int che rappresenta l' avatar scelto da computerPlayerTwo.
	 * @return Il numero dell' avatar scelto da computerPlayerTwo, se computerPlayerTwo non esiste in questa partita ritorna 0;
	 */
	public int getComputerPlayerTwoAvatarId() {
		if(computerPlayerTwo != null) return computerPlayerTwo.getAvatarId();
		else return 0;
	}
	
	/**
	 * Se computerPlayerThree è presente in questa partita allora viene restituito il valore int che rappresenta l' avatar scelto da computerPlayerThree.
	 * @return Il numero dell' avatar scelto da computerPlayerThree, se computerPlayerThree non esiste in questa partita ritorna 0;
	 */
	public int getComputerPlayerThreeAvatarId() {
		if(computerPlayerThree != null) return computerPlayerThree.getAvatarId();
		else return 0;
	}
	/**
	 * Ritorna il valore booleano true se la partita è in corso, altrimenti ritorna il valore booleano false;
	 * @return Ritorna true se la partita è in corso, false se la partita non è in corso;
	 */
	public boolean getGameIsRunning() {
		return gameIsRunning;
	}
	
	/**
	 * Permette di impostare lo stato della partita, definendo che è in corso se gli viene passato come parametro il valore booleano true, 
	 * altrimenti definendo che non è in corso se gli viene passato come parametro il valore booleano false.
	 * @param gameIsRunning Un parametro booleano che definisce se il gioco è in corso.
	 */
	public void setGameIsRunning(boolean gameIsRunning) {
	    this.gameIsRunning = gameIsRunning;
	}
	
	/**
	 * Ritorna il numero di giocatori che si intende avere in questa partita.
	 * Di default ha come valore 1.
	 * @return Il valore int che rappresenta il numero di giocatori della partita.
	 */
	public int getNumberOfPlayers() {
		return numberOfPlayers;
	}
	
	/**
	 * Permette di impostare il numero di giocatori che si vorranno avere in questa partita.
	 * Il numero è passato come valore int tramite il parametro numberOfPlayers, accetta solo numeri compatibili con gli effettivi giocatori che una partita può avere.
	 * @param numberOfPlayers Un valore int che definisce il numero di giocatori.
	 */
	public void setNumberOfPlayers(int numberOfPlayers) {
		if(numberOfPlayers > 0 && numberOfPlayers <= 4) this.numberOfPlayers = numberOfPlayers;
	}
	
	/**
	 * Ritorna il valore booleano true se è stato caricato un profilo utente differente da quello di default, altrimenti ritorna il valore booleano false;
	 * @return Il valore booleano true se è stato caricato un profilo utente differente da quello di default, altrimenti ritorna il valore booleano false;
	 */
	public boolean isProfileLoaded() {
		return profileLoaded;
	}
	
	/**
	 * Definisce che è stato caricato un profilo utente differente da quello di default. 
	 */
	private void setProfileLoaded() {
		profileLoaded = true;
	}
	
	/**
	 * Restituisce una stringa che rappresenta tutti i risultati della partita, ogni giocatore ha una propria riga.
	 * Se non è stato calcolato nessun risultato restituisce una stringa "No results available."
	 * @return Una stringa che rappresenta tutti i risultati della partita, se non è stato calcolato nessun risultato restituisce una stringa "No results available."
	 */
	public String getResults() {
		if(results != null)return results;
		return "No results available.";
	}
	
	/**
	 * Ritorna il valore booleano true se la partita è terminata e sono stati calcolati i risultati, altrimenti ritorna il valore booleano false;
	 * @return Il valore booleano true se la partita è terminata e sono stati calcolati i risultati, altrimenti ritorna il valore booleano false;
	 */
	public boolean getGameIsOver() {
		if(results != null)return gameIsOver;
		return gameIsOver;
	}
	
	/**
	 * Aumenta di 10 la scommessa dello humanPlayer.
	 */
	public void increaseHumanPlayerBet() {
		humanPlayer.increaseBet();
	}
	
	/**
	 * Decrementa di 10 la scommessa dello humanPlayer.
	 */
	public void decreaseHumanPlayerBet() {
		humanPlayer.decreaseBet();
	}
	
	/**
	 * Ritorna il valore booleano true se la scommessa è valida secondo le regole del gioco, poi sottrae i soldi della scommessa dai soldi dello humanplayer.
	 * Se la scommessa non è valida per le regole del gioco ritorna il valore booleano false.
	 * @return Il valore booleano true se la scommessa è valida per le regole del gioco, altrimenti ritorna il valore booleano false.
	 */
	public boolean isHumanPlayerBetAccepted() {
		return humanPlayer.isBetAccepted();
	}
	
	/**
	 * Permette di caricare un file profilo utente per il giocatore umano se il percorso passato come parametro è valido, 
	 * in seguito definisce che è stato caricato un profilo utente nella classe ModelManager.
	 * @param fileName Una stringa che rappresenta il nome del file da caricare.
	 */
	public void loadProfile(String fileName) {
		if(humanPlayer.loadProfile(fileName))this.setProfileLoaded();
	}
	
	/**
	 * Permette di salvare un file profilo utente per il giocatore umano, il file viene nominato con la stringa passata come parametro e aggiungendogli l'estensione .jbjp, 
	 * in seguito definisce che è stato caricato un profilo utente nella classe ModelManager.
	 * @param fileName Una stringa che rappresenta il nome del file da salvare.
	 */
	public void saveProfile(String fileName) {
		if(humanPlayer.saveProfile(fileName))this.setProfileLoaded();
	}
	
	/**
	 * Imposta il valore int dell' avatar di humanPlayer secondo il valore int passato come parametro.
	 * @param number Un valore int che rappresenta l' avatar dell' istanza di HumanPlayer.
	 */
	public void setHumanPlayerAvatar(int number) {
		humanPlayer.setAvatarId(number);
	}
	
	/**
	 * Imposta il nome di humanPlayer secondo la stringa passata come parametro.
	 * Solo la prima lettera della stringa rimarrà in maiuscolo.
	 * Se la stringa è lunga più 6 lettere viene troncata.
	 * @param name Una stringa che definirà il nome dell' istanza di HumanPlayer.
	 */
	public void setHumanPlayerName(String name) {
		if(name.length() >= 2) {//Se il nome inserito è di almeno due lettere.
			char firstChar = name.charAt(0);
			int length = name.length();
			if(length >= 6) humanPlayer.setName(firstChar + name.substring(1, 6).toLowerCase());
			else humanPlayer.setName(firstChar + name.substring(1, name.length()).toLowerCase());
		}
		else if(name.length() == 1) humanPlayer.setName(name);
		
	}
	
	/**
	 * Ritorna il valore booleano true se lo humanPlayer ha deciso di ricevere un' altra carta, altrimenti ritorna il valore booleano false.
	 * @return Il valore booleano true se lo humanPlayer ha deciso di ricevere un' altra carta, altrimenti ritorna il valore booleano false.
	 */
	public boolean getHumanPlayerHitDecision() {
		return humanPlayer.getHitStatus();
	}
	
	/**
	 * Fa consegnare dal dealer una carta allo humanPlayer se quest' ultimo ha deciso di ricevere un' altra carta.
	 */
	public void humanPlayerHit() {
		if(humanPlayer.getHitStatus()) this.dealCard(humanPlayer);
	}
	
	/**
	 * Definisce la decisione dello humanPlayer di non ricevere ulteriori carte.
	 */
	public void humanPlayerStay() {
		humanPlayer.stay();
	}
	
	/**
	 * Ad ogni giocatore artificiale che sta giocando la partita viene consegnata o meno una carta dal dealer in base alla decisione presa dal giocatore artificiale.
	 * Fino a quando il giocatore artificiale decide che vuole un' ulteriore carta quest' ultima gli viene consegnata.
	 */
	public void cpuPlayersDecide() {
		if(this.gameIsRunning) {
			for(BasicPlayer bp : players) {
				if(!bp.isHuman) {
					while(bp.getHitStatus()) {
						this.dealCard(bp);
						try {
							Thread.sleep(2000);
						} catch (InterruptedException e1) {
							e1.printStackTrace();
						}
					}	
				}
			}
		}
		
	}
	
	/**
	 * Imposta a 0 il numero delle partite giocate da humanPlayer.
	 */
	public void resetHumanPlayerPlayedGames() {
		humanPlayer.resetPlayedGames();
	}
	
	/**
	 * Imposta a 0 il livello di humanPlayer.
	 */
	public void resetHumanPlayerLevel() {
		humanPlayer.resetLevel();
	}
	
	/**
	 * Imposta a 0 il numero delle vittorie di humanPlayer.
	 */
	public void resetHumanPlayerWins() {
		humanPlayer.resetWins();
	}
	
	/**
	 * Imposta a 0 il numero delle sconfitte di humanPlayer.
	 */
	public void resetHumanPlayerLosses() {
		humanPlayer.resetLosses();
	}
	
	/**
	 * Ritorna il valore del jackpot della partita
	 * @return il valore del jackpot della partita
	 */
	public int getTotalJackpotValue() {
		return totalJackpot;
	}
	
	/**
	 * Calcola i risultati della partita confrontando i valori dei singoli punteggi dei giocatori e del dealer,
	 * definisce chi vince e chi perde e, se il giocatore umano ha vinto, lo paga secondo le regole del gioco,
	 * aggiorna i dati del profilo utente del giocatore umano basandosi sui risultati della partita appena giocata,
	 * aggiorna la stringa che rappresenta i risultati nella classe ModelManager,
	 * imposta la partita come terminata
	 * e infine notifica gli osservatori.
	 */
	public void comparisonAnsPayments() {   

		ArrayList <BasicPlayer> winners = new ArrayList();

		int jackpotToASingleWinner = totalJackpot;
		if(winners.size() > 0) jackpotToASingleWinner = totalJackpot/winners.size();//il jackpot viene diviso equamente tra più vincitori se hanno pareggiato, altrimenti rimane intero
		
		if(dealer.getHandValue() == 21) dealer.win();// se il dealer ha fatto 21 perdono tutti
		else if(dealer.getHandValue() > 21) {
			Map <BasicPlayer, Integer> results = players.stream()//stream di Player
					  							.collect(Collectors.toMap(Function.identity(), p -> p.getHandValue()));//aggiunta a una mappa
			
			
			List <BasicPlayer> playersUnder22 = results.entrySet().stream()//stream coppie chiave valore
										 		.filter(basicPlayer -> basicPlayer.getValue() <= 21)//filtraggio delle entries
										 		.map(Map.Entry::getKey)//estrazione solo delle chiavi dalle entries filtrate
										 		.collect(Collectors.toList());//inserimento in una lista
			
			if(playersUnder22.size() == 0) dealer.win();//se nessuno è stato sotto al 22 vince il dealer
			else {//altrimenti determina chi ha fatto il punteggio più alto
				int max = 0;
				for(BasicPlayer bp : playersUnder22) if(bp.getHandValue() > max && bp.getHandValue() > max) max = bp.getHandValue();//maggiore di dealer ma anche di altri player che hanno fatto più di dealer
				for(BasicPlayer bp : playersUnder22) {
					if(bp.getHandValue() == max) {
						winners.add(bp);
						bp.win();
					}
				}
				//se lo humanPlayer vince viene pagato e gli viene restituito quello che aveva puntato
				for(BasicPlayer bp : winners) if(bp.isHuman) humanPlayer.updateMoney(jackpotToASingleWinner + bp.getBet());
			}

		}
		
		else if(dealer.getHandValue() < 21) {
			
			Map <BasicPlayer, Integer> results = players.stream()//stream di Player
												.collect(Collectors.toMap(Function.identity(), p -> p.getHandValue()));//aggiunta a una mappa


			List <BasicPlayer> playersOverTheDealer = results.entrySet().stream()//stream coppie chiave valore
											 		.filter(basicPlayer -> basicPlayer.getValue() <= 21 && basicPlayer.getValue() > dealer.getHandValue())//filtraggio delle entries
											 		.map(Map.Entry::getKey)//estrazione solo delle chiavi dalle entries filtrate
											 		.collect(Collectors.toList());//inserimento in una lista
			
			if(playersOverTheDealer.size() == 0) dealer.win();//se nessuno ha fatto meno di 22 e più del dealer
			else {
				int maxScore = 0;
				// determina il punteggio più alto tra i player
				for(BasicPlayer bp : playersOverTheDealer) if(bp.getHandValue() > dealer.getHandValue() && bp.getHandValue() > maxScore) maxScore = bp.getHandValue();//il punteggio deve essere più alto del dealer ma anche più alto di qualsiasi altro player che è più alto del dealer
				for(BasicPlayer bp : playersOverTheDealer) {//aggiunge i player che hanno il punteggio massimo ai vincitori
					if(bp.getHandValue() == maxScore) {
						winners.add(bp);
						bp.win();
					}
				}//se lo humanPlayer vince viene pagato e gli viene restituito quello che aveva puntato
				for(BasicPlayer bp : winners) if(bp.isHuman) humanPlayer.updateMoney(jackpotToASingleWinner + bp.getBet());
			}
													  
		}
		
		String result = "";
		
		if(winners.size() == 0) {//se non ci sono vincitori ha vinto il dealer
			result = "Dealer wins! Score: " + dealer.getHandValue() + "\n";
			for(BasicPlayer bp : players) {//aggiungo tutti i perdenti con i loro punteggi
				result += bp.getPlayerName() + " loose. Score: " + bp.getHandValue() + "\n";
			}
		}
		else {
			result += "Dealer loose. Score: " + dealer.getHandValue() + "\n";//aggiungo in cima che il dealer ha perso
			for(BasicPlayer bp : players) {
				if(winners.contains(bp)) result += bp.getPlayerName() + " wins! Score: " + bp.getHandValue() + "\n";//se il basicPlayer vince
				else result +=  bp.getPlayerName() + " loose. Score: " + bp.getHandValue() + "\n";//se il basicPlayer perde				
			}
		}
		
		humanPlayer.increaseNumberOfPlayedGames();
		humanPlayer.levelUp();
		if(humanPlayerInfo.hasWon()) humanPlayer.addAVictory();
		else humanPlayer.addALoss();
		
		results = result;
		gameIsOver = true;
		
		setChanged();
		notifyObservers();
	}

}
