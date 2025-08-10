package controller;

import model.ModelManager;
import view.AudioManager;
import view.GameView;

import java.awt.event.ActionListener;

/**
 * Questa classe assegna tutte le azioni ai vari pulsanti e gestisce l' intera applicazione definendo lo svolgimento di una partita.
 */
public class Main{

	/**
	 * Il metodo main del gioco.
	 * @param args Un array di String.
	 */
	public static void main(String[] args) {
		
		ModelManager modelManager = ModelManager.getInstance();
		GameView gameView = GameView.getInstance();
		gameView.setVisible(true);
		modelManager.addObserver(gameView);
		
		ActionListener pal = new PlayActionListener();
		ActionListener exit = new ExitActionListener();
		ActionListener avatar1Button = new RadioButton1ActionListener();
		ActionListener avatar2Button = new RadioButton2ActionListener();
		ActionListener avatar3Button = new RadioButton3ActionListener();
		ActionListener avatar4Button = new RadioButton4ActionListener();
		ActionListener resetLevelActionListener = new ResetLevelActionListener();
		ActionListener resetWinsActionListener = new ResetWinsActionListener();
		ActionListener resetLossesActionListener = new ResetLossesActionListener();
		ActionListener resetGamesActionListener = new ResetGamesActionListener();
		ActionListener onePlayerSelected = new RadioButtonOnePlayerActionListener();
		ActionListener twoPlayersSelected = new RadioButtonTwoPlayersActionListener();
		ActionListener threePlayersSelected = new RadioButtonThreePlayersActionListener();
		ActionListener fourPlayersSelected = new RadioButtonFourPlayersActionListener();
		ActionListener loadProfileActionListener = new LoadProfileActionListener();
		ActionListener saveProfileActionListener = new SaveProfileActionListener();
		ActionListener saveChangesActionListener = new SaveChangesActionListener();
		ActionListener changeAvatarActionListener = new ChangeAvatarActionListener();
		
 		gameView.getMenuPanel().addPlayActionListener(pal);
 		gameView.getMenuPanel().addExitActionListener(exit);
		gameView.getMenuPanel().addRadioButton1ActionListener(avatar1Button);
		gameView.getMenuPanel().addRadioButton2ActionListener(avatar2Button);
		gameView.getMenuPanel().addRadioButton3ActionListener(avatar3Button);
		gameView.getMenuPanel().addRadioButton4ActionListener(avatar4Button);
		gameView.getMenuPanel().addResetLevelActionListener(resetLevelActionListener);
		gameView.getMenuPanel().addResetWinsActionListener(resetWinsActionListener);
		gameView.getMenuPanel().addResetLossesActionListener(resetLossesActionListener);
		gameView.getMenuPanel().addResetGamesActionListener(resetGamesActionListener);
		gameView.getMenuPanel().addOnePlayerActionListener(onePlayerSelected);
		gameView.getMenuPanel().addTwoPlayersActionListener(twoPlayersSelected);
		gameView.getMenuPanel().addThreePlayersActionListener(threePlayersSelected);
		gameView.getMenuPanel().addFourPlayersActionListener(fourPlayersSelected);
		gameView.getMenuPanel().addLoadProfileActionListener(loadProfileActionListener);
		gameView.getMenuPanel().addSaveProfileActionListener(saveProfileActionListener);
		gameView.getMenuPanel().addSaveChangesActionListener(saveChangesActionListener);
		gameView.getMenuPanel().addChangeAvatarActionListener(changeAvatarActionListener);
		
		while(true){
			
			AudioManager.getInstance().playBackgroundMusicMenu();
			
			while(!modelManager.getGameIsRunning()) {// MENU LOOP. Il menu viene aggiornato ogni 60 millisecondi per mostrare le operazioni che si stanno effettuando.
				gameView.getMenuPanel().setVisible(true);
				try {
					Thread.sleep(60);                 
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				gameView.getMenuPanel().repaint();		
			}
			
			gameView.getMenuPanel().setVisible(false);//Dopo aver cliccato su play il menu viene nascosto.
			modelManager.createPlayers();//Prima di creare il pannello di gioco crea i giocatori.
			gameView.createGamePanel();

			while (modelManager.getGameIsRunning()){   //GAME LOOP
				
				AudioManager.getInstance().stopBackgroundMusicMenu();
				
				if(modelManager.humanPlayerInfo.getMoney() == 0) {//Se il profilo utente caricato ha i soldi a 0 allora viene chiesto di creare un nuovo profilo per giocare ancora, e si esce dall' applicazione
					AudioManager.getInstance().playNotificationSound();
					gameView.loseAllMoney.showMessageDialog(gameView, "This profile doesn't have available money. If you want to play again please restart the game and create a new profile or load a profile with money available.");
					System.exit(0);	
				}

				AudioManager.getInstance().playBackgroundMusicGame();

				int numberChoice = 3;//Far restare nel loop dell' impostazione della scommessa dello human player fino a quando la sua scommessa non è approvata.
				
				while(numberChoice != 0) {            //SET BET LOOP
					int choice = gameView.setTheBet.showOptionDialog(gameView, "Minimun bet is 10." + "\n" + "\n" + "Set your bet: " + "\n" + modelManager.humanPlayerInfo.getHumanPlayerBet(), "Available Money = " + modelManager.humanPlayerInfo.getTemporaryMoney(), gameView.setTheBet.DEFAULT_OPTION, gameView.setTheBet.INFORMATION_MESSAGE, null, gameView.betOptions, gameView.betOptions[0]);
					AudioManager.getInstance().playNotificationSound();
					
					if(choice == 2) {
						if(modelManager.isHumanPlayerBetAccepted()) {//Se viene cliccato su "Done" esce dal loop solo se la scommessa viene approvata.
							modelManager.determinateJackPot();
							numberChoice = 0;
						}			
					}
					else if(choice == 0) {
						modelManager.increaseHumanPlayerBet();
					}
					else if(choice == 1) {
						modelManager.decreaseHumanPlayerBet();
					}
				}

				modelManager.dealACardToAllPlayers();
				
				modelManager.dealACardToDealer();
				
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e1) {
					e1.printStackTrace();
				}
				
				modelManager.dealACardToAllPlayers();
				
				while(modelManager.getHumanPlayerHitDecision()) {
					int choice = gameView.hitOrStayDialog.showOptionDialog(gameView, "Hit or Stay ?", "Take a decision please.", gameView.hitOrStayDialog.DEFAULT_OPTION, gameView.hitOrStayDialog.INFORMATION_MESSAGE, null, gameView.hitOrStayOptions, gameView.hitOrStayOptions[0]);
					AudioManager.getInstance().playNotificationSound();
					
					if(choice == 0) modelManager.humanPlayerHit();

					if(choice == 1) modelManager.humanPlayerStay();
				}
				
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e1) {
					e1.printStackTrace();
				}
				
				modelManager.cpuPlayersDecide();
				
				modelManager.dealerS17();
				
				modelManager.comparisonAnsPayments();
				
				if(modelManager.isProfileLoaded()) {//Se era caricato un profilo utente diverso da quello di default sovrascrive il profilo aggiornandolo con i dati della partita appena fatta.
					modelManager.saveProfile(GameView.getInstance().getMenuPanel().getSelectedFile() + "");
				}
				
				AudioManager.getInstance().stopBackgroundMusicGame();
				
				gameView.winOrLoose.showMessageDialog(gameView, modelManager.getResults());
						
				if(modelManager.humanPlayerInfo.getMoney() == 0) {//Se lo human player non ha più soldi viene mostrato la finestra di Game Over e si esce dall' applicazione.
					AudioManager.getInstance().playNotificationSound();
					gameView.loseAllMoney.showMessageDialog(gameView, "Game Over. You lost all your money.");
					modelManager.setGameIsRunning(false);
					System.exit(0);	
				}		
				
				AudioManager.getInstance().playNotificationSound();
				
				//Apre una finestra di dialogo per decidere cosa si vuole fare dopo che la patita è finita.
				int choice = gameView.playAgain.showOptionDialog(gameView, "", "Do you want to play again ?", gameView.playAgain.DEFAULT_OPTION, gameView.playAgain.INFORMATION_MESSAGE, null, gameView.playAgainOptions, gameView.playAgainOptions[0]);

				if(choice == 0) {//Gioca una nuova partita con le stesse impostazioni e contro gli stessi giocatori della partita precedente.
					ModelManager.getInstance().newGame();
					gameView.repaint();			
				}
				else if(choice == 1) {//Esce dall' applicazione.
					System.exit(0);
				}
				else {//Va al menu in attesa delle nuove impostazioni per una nuova partita.
					modelManager.setGameIsRunning(false);
					gameView.removeGamePanel();
					modelManager.removeComputerPlayers();
					modelManager.newGame();			
				}
			}
		}
	}

}
