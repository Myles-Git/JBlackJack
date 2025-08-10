package view;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import javax.swing.JPanel;

import model.Card;
import model.ModelManager;

/**
 * Questa classe rappresenta la schermata di gioco.
 */
public class GamePanel extends JPanel{
	
	/**
	 * L' immagine di sfondo.
	 */
	private Image background;
	/**
	 * L' istanza della classe IdToImage per rappresentare le carte.
	 */
	private IdToImage iti;
	/**
	 * L' immagine di una carta girata.
	 */
	private Image hiddenCard;
	/**
	 * L' immagine dell' avatar gufo.
	 */
	private Image avatarGufo;
	/**
	 * L' immagine dell' avatar uccello.
	 */
	private Image avatarUccello;
	/**
	 * L' immagine dell' avatar leopardo.
	 */
	private Image avatarLeopardo;
	/**
	 * L' immagine dell' avatar gallo.
	 */
	private Image avatarGallo;
	
	/**
	 * Costruttore di GamePanel.
	 * Viene impostato il layout a null per posizionare gli elementi manualmente.
	 * Viene assegnato al campo iti un' istanza della classe IdToImage.
	 * Assegnagna i campi delle immagini alle relative immagini.
	 */
	public GamePanel() {
		
		setLayout(null);

		iti = IdToImage.getInstance();
		
		try {
			background = ImageIO.read(new File("Resources/Background Images/Background.jpg"));
			
			hiddenCard = ImageIO.read(new File("Resources/Card Images/purple_back.png"));
			
			avatarGufo = ImageIO.read(new File("Resources/Avatar Images/avatarGufo.png"));
			avatarUccello = ImageIO.read(new File("Resources/Avatar Images/avatarUccello.png"));
			avatarLeopardo = ImageIO.read(new File("Resources/Avatar Images/avatarLeopardo.png"));
			avatarGallo = ImageIO.read(new File("Resources/Avatar Images/avatarGallo.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	/**
	 * Disegna lo sfondo.
	 * Disegna i rettangoli destinati alle carte dei giocatori e al dealer.
	 * Disegna gli avatar scelti.
	 * Disegna i rettangoli e le stringhe al loro interno che conterranno i valori del jackpot, della scommessa, dei soldi e del punteggio attuale dello humanPlayer.
	 * Disegna le carte di ogni mano dei giocatori e del dealer presenti nella partita.
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		
		g2.drawImage(background, 0, 0, this);
		
		g2.drawRoundRect(775, 765, 350, 90, 50, 50);//sotto
		g2.drawRoundRect(330, 355, 90, 350, 50, 50);//sx
		g2.drawRoundRect(1500, 350, 90, 350, 50, 50);//dx
		g2.drawRoundRect(775, 216, 350, 90, 50, 50);//sopra
		
		g2.drawRoundRect(775, 490, 350, 90, 50, 50);//centro
	
		if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 1) {
			g2.drawImage(avatarGufo, 1180, 810, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 2) {
			g2.drawImage(avatarUccello, 1180, 810, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 3) {
			g2.drawImage(avatarLeopardo, 1180, 810, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 4) {
			g2.drawImage(avatarGallo, 1180, 810, this);
		}
		

		if(ModelManager.getInstance().getComputerPlayerOneAvatarId() == 1) {
			g2.drawImage(avatarGufo, 250, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerOneAvatarId() == 2) {
			g2.drawImage(avatarUccello, 250, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerOneAvatarId() == 3) {
			g2.drawImage(avatarLeopardo, 250, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerOneAvatarId() == 4) {
			g2.drawImage(avatarGallo, 250, 480, this);
		}

		if(ModelManager.getInstance().getComputerPlayerTwoAvatarId() == 1) {
			g2.drawImage(avatarGufo, 1180, 230, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerTwoAvatarId() == 2) {
			g2.drawImage(avatarUccello, 1180, 230, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerTwoAvatarId() == 3) {
			g2.drawImage(avatarLeopardo, 1180, 230, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerTwoAvatarId() == 4) {
			g2.drawImage(avatarGallo, 1180, 230, this);
		}
		
		if(ModelManager.getInstance().getComputerPlayerThreeAvatarId() == 1) {
			g2.drawImage(avatarGufo, 1620, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerThreeAvatarId() == 2) {
			g2.drawImage(avatarUccello, 1620, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerThreeAvatarId() == 3) {
			g2.drawImage(avatarLeopardo, 1620, 480, this);
		}
		else if(ModelManager.getInstance().getComputerPlayerThreeAvatarId() == 4) {
			g2.drawImage(avatarGallo, 1620, 480, this);
		}		
				
		g2.drawRect(652, 770, 100, 30);
		int score = ModelManager.getInstance().humanPlayerInfo.getHumanPlayerHandValue();
		g2.drawString("Score: " + score, 680, 790);
		
		g2.drawRect(652, 805, 100, 30);
		int bet = ModelManager.getInstance().humanPlayerInfo.getHumanPlayerBet();
		g2.drawString("Bet: " + bet, 680, 825);
		
		g2.drawRect(1150, 770, 120, 30);
		double money = ModelManager.getInstance().humanPlayerInfo.getMoney();

		g2.drawString("Money: " + (money), 1160, 790); 
		
		g2.drawRect(850, 380, 200, 30);
		int totalJackpot = ModelManager.getInstance().getTotalJackpotValue();
		g2.drawString("Total Jackpot: " + totalJackpot, 900, 400);
		
		
		int indexHumanPlayer = 0;
		for(Card c : ModelManager.getInstance().getHumanPlayerListOfCards())//HUMAN PLAYER
		{	
			if(indexHumanPlayer == 0) {//prima carta
				
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 800, 770, 55, 80, this);				 
				indexHumanPlayer += 1;
			}
			else if(indexHumanPlayer == 1) {//seconda carta

				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 860, 770, 55, 80, this);
				indexHumanPlayer += 1;
			}
			else if(indexHumanPlayer == 2) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 920, 770, 55, 80, this);
				indexHumanPlayer += 1;
			}
			else if(indexHumanPlayer == 3) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 980, 770, 55, 80, this);
				indexHumanPlayer += 1;
			}
			else if(indexHumanPlayer == 4) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 1040, 770, 55, 80, this);
				indexHumanPlayer += 1;
			}
			
		}

		int indexDealer = 0;
		for(Card c : ModelManager.getInstance().getDealerListOfCards())//DEALER
		{	
			if(indexDealer == 0) {//prima carta
				g2.drawImage(hiddenCard, 800, 495, 55, 80, this);
				indexDealer += 1;
			}
			else if(indexDealer == 1) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 860, 495, 55, 80, this);
				indexDealer += 1;
			}
			else if(indexDealer == 2) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 920, 495, 55, 80, this);
				indexDealer += 1;
			}
			else if(indexDealer == 3) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 980, 495, 55, 80, this);
				indexDealer += 1;
			}
			else if(indexDealer == 4) {
				g2.drawImage(iti.getIdToImageMap().get(c.getId()), 1040, 495, 55, 80, this);
				indexDealer += 1;
			}
			
		}
		
		if(ModelManager.getInstance().getNumberOfPlayers() > 2)//CPU 2
		{
			int indexComputerPlayerTwo = 0;
			for(Card c : ModelManager.getInstance().getCpuTwoListOfCards())
			{
				if(indexComputerPlayerTwo == 0) {//prima carta
					g2.drawImage(hiddenCard, 1040, 220, 55, 80, this); 
					indexComputerPlayerTwo += 1;
				}
				else if(indexComputerPlayerTwo == 1) {
					g2.drawImage(iti.getIdToImageMap().get(c.getId()), 980, 220, 55, 80, this);
					indexComputerPlayerTwo += 1;
				}
				else if(indexComputerPlayerTwo == 2) {
					g2.drawImage(iti.getIdToImageMap().get(c.getId()), 920, 220, 55, 80, this);
					indexComputerPlayerTwo += 1;
				}
				else if(indexComputerPlayerTwo == 3) {
					g2.drawImage(iti.getIdToImageMap().get(c.getId()), 860, 220, 55, 80, this); 
					indexComputerPlayerTwo += 1;
				}
				else if(indexComputerPlayerTwo == 4) {
					g2.drawImage(iti.getIdToImageMap().get(c.getId()), 800, 220, 55, 80, this); 
					indexComputerPlayerTwo += 1;
				}
			
			}
		}
			
		if(ModelManager.getInstance().getNumberOfPlayers() > 1)//CPU1
		{	

			int indexComputerPlayerOne = 0;
			
			for(Card c : ModelManager.getInstance().getCpuOneListOfCards())
			{
				if(indexComputerPlayerOne == 0) {//prima carta
					AffineTransform trans = new AffineTransform();
					trans.rotate( Math.toRadians(90) );
					trans.translate(370, -415);//secondo parametro è angolo carta in alto a sx
					g2.drawImage(hiddenCard.getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
					
					indexComputerPlayerOne += 1;
				}
				else if(indexComputerPlayerOne == 1) {
					AffineTransform trans = new AffineTransform();
					trans.rotate( Math.toRadians(90) );
					trans.translate(430, -415);
					g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
					
					indexComputerPlayerOne += 1;
				}
				else if(indexComputerPlayerOne == 2) {
					AffineTransform trans = new AffineTransform();
					trans.rotate( Math.toRadians(90) );
					trans.translate(490, -415);
					g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
					indexComputerPlayerOne += 1;
				}
				else if(indexComputerPlayerOne == 3) {
					AffineTransform trans = new AffineTransform();
					trans.rotate( Math.toRadians(90) );
					trans.translate(550, -415);
					g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
					indexComputerPlayerOne += 1;
				}
				else if(indexComputerPlayerOne == 4) {
					AffineTransform trans = new AffineTransform();
					trans.rotate( Math.toRadians(90) );
					trans.translate(610, -415);
					g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
					indexComputerPlayerOne += 1;
				}
			
			}
		}

			if(ModelManager.getInstance().getNumberOfPlayers() > 3)// CPU 3
			{
				int indexComputerPlayerThree = 0;
				for(Card c : ModelManager.getInstance().getCpuThreeListOfCards())
				{
					if(indexComputerPlayerThree == 0) {//prima carta
						AffineTransform trans = new AffineTransform();
						trans.rotate( Math.toRadians(90) );
						trans.translate(370, -1585);
						g2.drawImage(hiddenCard.getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
						
						indexComputerPlayerThree += 1;
					}
					else if(indexComputerPlayerThree == 1) {
						AffineTransform trans = new AffineTransform();
						trans.rotate( Math.toRadians(90) );
						trans.translate(430, -1585);
						g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
						
						indexComputerPlayerThree += 1;
					}
					else if(indexComputerPlayerThree == 2) {
						AffineTransform trans = new AffineTransform();
						trans.rotate( Math.toRadians(90) );
						trans.translate(490, -1585);
						g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
						indexComputerPlayerThree += 1;
					}
					else if(indexComputerPlayerThree == 3) {
						AffineTransform trans = new AffineTransform();
						trans.rotate( Math.toRadians(90) );
						trans.translate(550, -1585);
						g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
						indexComputerPlayerThree += 1;
					}
					else if(indexComputerPlayerThree == 4) {
						AffineTransform trans = new AffineTransform();
						trans.rotate( Math.toRadians(90) );
						trans.translate(610, -1585);
						g2.drawImage(iti.getIdToImageMap().get(c.getId()).getScaledInstance(55, 80, Image.SCALE_SMOOTH), trans, this);
						indexComputerPlayerThree += 1;
					}
				
				}
			}
	
	}

}
