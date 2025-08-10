package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.GameView;

/**
 * Questa classe espone un metodo per mostrare la finestra di dialogo con le istruzioni su come cambiare l' avatar del profilo utente caricato.
 */
public class ChangeAvatarActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		GameView.getInstance().getMenuPanel().getMessageChangeAvatar().showMessageDialog(GameView.getInstance(), "To change your avatar please select it from Profile Creator and then press Save Changes");		
	}

}