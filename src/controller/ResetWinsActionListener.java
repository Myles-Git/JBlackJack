package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.GameView;

/**
 * Questa classe espone un metodo per definire che è stato premuto il bottone "Reset Wins".
 */
public class ResetWinsActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		GameView.getInstance().getMenuPanel().resetWinsSelected(true);
	}

}
