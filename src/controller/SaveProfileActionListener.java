package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ModelManager;
import view.GameView;

/**
 * Questa classe espone un metodo che agisce solo se l'utente ha confermato la selezione e non se annulla o esce dalla finestra di salvataggio, sovrascrive il nome dello humanPlayer con il nickname definito nel menu di gioco, imposta l' avatar dello humanPlayer in base alla selezione dell' utente nel menu di gioco, salva il profilo utente, pulisce i campi di inseririmento testo dopo eventuali inserimenti da parte dell' utente, definisce il percorso del file salvato, infine carica il profilo appena salvato.
 */
public class SaveProfileActionListener implements ActionListener{
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		//JFileChooser.APPROVE_OPTION è uguale a 0.
		
		if(GameView.getInstance().getMenuPanel().showSaveDialog(GameView.getInstance()) == 0) {//solo se l'utente ha confermato la selezione e non se annulla o esce dal diaolog
			ModelManager.getInstance().setHumanPlayerName(GameView.getInstance().getMenuPanel().getNickname());//salva quello scritto in textfield come nome dello humanPlayer
			ModelManager.getInstance().setHumanPlayerAvatar(GameView.getInstance().getMenuPanel().getSelectedAvatarId());//imposta l' avatar in base al numero scelto
			ModelManager.getInstance().saveProfile(GameView.getInstance().getMenuPanel().getSelectedFile() + "");
			GameView.getInstance().getMenuPanel().resetText();//resetta i campi dei testi a vuoti
			String filePath = "" + GameView.getInstance().getMenuPanel().getSelectedFile();
			ModelManager.getInstance().loadProfile(filePath);
		}
		
	}

}
