package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.GameView;

/**
 * Questa classe espone un metodo per definire che è stata selezionata l' opzione 4 riguardante l' avatar.
 */
public class RadioButton4ActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		GameView.getInstance().getMenuPanel().setSelectedAvatarId(4);
	}

}