package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ModelManager;
import view.GameView;

/**
 * Questa classe espone un metodo che: se viene definito un nuovo nickname sovrascrive il nome dello humanPlayer con il nickname definito nel profile manager nel menu di gioco, se è stato cliccato sul bottone "Reset Played Games" imposta a 0 le partite giocate dallo humanPlayer, se è stato cliccato sul bottone "Reset Level" imposta a 0 il livello dallo humanPlayer, se è stato cliccato sul bottone "Reset Wins" imposta a 0 il numero di partite vinte dallo humanPlayer, se è stato cliccato sul bottone "Reset Losses" imposta a 0 il numero di partite perse dallo humanPlayer,imposta l' avatar dello human player in base all' avatar selezionato nel menu, se era caricato un profilo utente diverso da quello di default lo sovrascrive con le modifiche effettuate, pulisce i campi di inseririmento testo dopo eventuali inserimenti da parte dell' utente, definisce il percorso del file salvato, se era caricato un profilo uente diverso da quello di default lo ricarica con le modifiche effettuate, infine reimposta a false ciò che definisce se è stato cliccato uno dei bottoni di reset.
 */
public class SaveChangesActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		
		String nickname = "";

		if(!GameView.getInstance().getMenuPanel().getNewNickname().equals("")){     //se il campo del nuovo nickname non è vuoto salva in newNickname il nome nuovo
			nickname = GameView.getInstance().getMenuPanel().getNewNickname();
			ModelManager.getInstance().setHumanPlayerName(nickname);
		}
		else nickname = ModelManager.getInstance().humanPlayerInfo.getNickname();
		
		if(GameView.getInstance().getMenuPanel().isResetPlayedGamesSelected()) ModelManager.getInstance().resetHumanPlayerPlayedGames();
		if(GameView.getInstance().getMenuPanel().isResetLevelSelected()) ModelManager.getInstance().resetHumanPlayerLevel();
		if(GameView.getInstance().getMenuPanel().isResetWinsSelected()) ModelManager.getInstance().resetHumanPlayerWins();
		if(GameView.getInstance().getMenuPanel().isResetLossesSelected()) ModelManager.getInstance().resetHumanPlayerLosses();
		
		
		ModelManager.getInstance().setHumanPlayerAvatar(GameView.getInstance().getMenuPanel().getSelectedAvatarId());//imposta l' avatar in base al numero scelto
		if(ModelManager.getInstance().isProfileLoaded())ModelManager.getInstance().saveProfile(GameView.getInstance().getMenuPanel().getSelectedFile() + "");// se è caricato un profilo diverso da quello di default
		GameView.getInstance().getMenuPanel().resetText();//resetta i campi dei testi a vuoti
		String filePath = "" + GameView.getInstance().getMenuPanel().getSelectedFile();
		if(ModelManager.getInstance().isProfileLoaded())ModelManager.getInstance().loadProfile(filePath);// se prof is load
		
		//resetta i campi booleani per poter vedere se vengono ricliccati:
		GameView.getInstance().getMenuPanel().resetPlayedGamesSelected(false);
		GameView.getInstance().getMenuPanel().resetLevelSelected(false);
		GameView.getInstance().getMenuPanel().resetWinsSelected(false);
		GameView.getInstance().getMenuPanel().resetLossesSelected(false);
	}

}
