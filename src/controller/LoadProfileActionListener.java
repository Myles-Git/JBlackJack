package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ModelManager;
import view.GameView;

/**
 * Questa classe espone un metodo che agisce solo se l'utente ha cliccato su apri e non se annulla o esce dalla finestra di caricamento, definisce il percorso del file selezionato, infine carica il profilo.
 */
public class LoadProfileActionListener implements ActionListener{

	//JFileChooser.APPROVE_OPTION è uguale a 0.
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(GameView.getInstance().getMenuPanel().showLoadDialog(GameView.getInstance()) == 0) {//solo se è stato cliccato su apri			
			String filePath = "" + GameView.getInstance().getMenuPanel().getSelectedFile();
			ModelManager.getInstance().loadProfile(filePath);
		}	
	}

}
