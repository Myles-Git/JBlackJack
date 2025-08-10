package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.ModelManager;

/**
 * Questa classe espone un metodo per sancire l' inizio del gioco impostando che il gioco è in corso.
 */
public class PlayActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		ModelManager.getInstance().setGameIsRunning(true);	
	}

}
