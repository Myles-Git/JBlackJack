package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Questa classe espone un metodo per permette di uscire dall' applicazione.
 */
public class ExitActionListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		System.exit(0);
	}

}