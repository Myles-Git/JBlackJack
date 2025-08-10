package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ModelManager;

/**
 * Questa classe espone un metodo per impostare il numero dei giocatori a 3.
 */
public class RadioButtonThreePlayersActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		ModelManager.getInstance().setNumberOfPlayers(3);
	}

}
