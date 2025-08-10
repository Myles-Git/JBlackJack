package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Definisce e costruisce una classe che rappresenta una finestra con animazione.
 * L' animazione rappresenta il passaggio di una carta dal dealer a un giocatore.
 */
public class AnimationPanel extends JPanel{
	
	/**
	 * La coordinata rappresentante la posizione orizzontale.
	 */
	private int x;
	/**
	 * La coordinata rappresentante la posizione verticale.
	 */
	private int y;
	/**
	 * L' immagine usata per l' animazione.
	 */
	private Image img;
	/**
	 * Il nome di chi riceve la carta.
	 */
	private String receivingPlayer;

	/**
	 * Costruttore di AnimationPanel.
	 * Imposta il colore dello sfondo a nero.
	 * Defisce con x la posizione orizzontale dell' immagine e con y la posizione verticale.
	 * Imposta a vuoto il nome di chi riceve la carta.
	 */
	public AnimationPanel() {

		setBackground(Color.BLACK);

		x = 0;
		y = 30;
		receivingPlayer = "";
		
		try {
			img = ImageIO.read(new File("Resources/Card Images/red_back_deck.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Incrementa la posizione della x di 1 e ridisegna il pannello.
	 */
	private void refresh() {
		if(x < 295) {
			x += 1;
			repaint();		
		}	
	}
	
	/**
	 * Definisce il nome di chi sta ricevendo la carta.
	 * @param receivingPlayer La stringa rappresentante il nome di chi riceve la carta.
	 */
	public void setReceivingPlayer(String receivingPlayer) {
		this.receivingPlayer = receivingPlayer;
	}
	
	/**
	 * Imposta il colore e il font delle stringhe da disegnare sul pannello.
	 * Disegna le stringhe.
	 * Disegna l' immagine della carta alle coordinate x e y.
	 * Crea un ActionListener che esegue il metodo privato refresh.
	 * Crea un Timer a cui viene passato l' ActionListener e gli viene indicato di eseguire l' azione dell' ActionListener ogni 10 millisecondi.
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		
		g2.setColor(Color.GREEN);
		g2.setFont(new Font("TimesRoman", Font.PLAIN, 14));
		
		g2.drawString("DELIVERY CARD BAR", 100, 20);
		g2.drawString("Dealer", 10, 20);
		g2.drawString(receivingPlayer, 300, 20);
		
		g2.drawImage(img, x, y, this);

		ActionListener al = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {	
				refresh();
			}	
		};
		Timer t = new Timer(10, al);
		t.start();
	}

}