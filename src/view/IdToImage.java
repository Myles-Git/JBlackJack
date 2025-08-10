package view;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;

/**
 * Questa classe mappa l'identificativo di una carta alla sua relativa immagine.
 */
public class IdToImage {
	
	private static IdToImage instance;
	private HashMap<Integer, Image> idToImageMap;

	private Image clubsAce;
	private Image clubsTwo;
	private Image clubsThree;
	private Image clubsFour;
	private Image clubsFive;
	private Image clubsSix;
	private Image clubsSeven;
	private Image clubsEight;
	private Image clubsNine;
	private Image clubsTen;
	private Image clubsJack;
	private Image clubsQueen;
	private Image clubsKing;
	
	private Image diamondsAce;
	private Image diamondsTwo;
	private Image diamondsThree;
	private Image diamondsFour;
	private Image diamondsFive;
	private Image diamondsSix;
	private Image diamondsSeven;
	private Image diamondsEight;
	private Image diamondsNine;
	private Image diamondsTen;
	private Image diamondsJack;
	private Image diamondsQueen;
	private Image diamondsKing;
	
	private Image spadesAce;
	private Image spadesTwo;
	private Image spadesThree;
	private Image spadesFour;
	private Image spadesFive;
	private Image spadesSix;
	private Image spadesSeven;
	private Image spadesEight;
	private Image spadesNine;
	private Image spadesTen;
	private Image spadesJack;
	private Image spadesQueen;
	private Image spadesKing;
	
	private Image heartsAce;
	private Image heartsTwo;
	private Image heartsThree;
	private Image heartsFour;
	private Image heartsFive;
	private Image heartsSix;
	private Image heartsSeven;
	private Image heartsEight;
	private Image heartsNine;
	private Image heartsTen;
	private Image heartsJack;
	private Image heartsQueen;
	private Image heartsKing;
	
	/**
	 * Se non esiste una istanza della classe IdToImage questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di IdToImage.
	 */
	public static IdToImage getInstance() {
		if(instance == null) instance = new IdToImage();
		return instance;
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza di IdToImage tramite il metodo getIstance.
	 * Assegna al campo idToImageMap una HashMap e la popola, le chiavi sono gli identificativi e i valori sono le relative immagini delle carte.
	 */
	private IdToImage() {
		
		idToImageMap = new HashMap<>();
		
		try {
			
			clubsAce = ImageIO.read(new File("Resources/Card Images/AC.png"));
			clubsTwo = ImageIO.read(new File("Resources/Card Images/2C.png"));
			clubsThree = ImageIO.read(new File("Resources/Card Images/3C.png"));
			clubsFour = ImageIO.read(new File("Resources/Card Images/4C.png"));
			clubsFive = ImageIO.read(new File("Resources/Card Images/5C.png"));
			clubsSix = ImageIO.read(new File("Resources/Card Images/6C.png"));
			clubsSeven = ImageIO.read(new File("Resources/Card Images/7C.png"));
			clubsEight = ImageIO.read(new File("Resources/Card Images/8C.png"));
			clubsNine = ImageIO.read(new File("Resources/Card Images/9C.png"));
			clubsTen = ImageIO.read(new File("Resources/Card Images/10C.png"));
			clubsJack = ImageIO.read(new File("Resources/Card Images/JC.png"));
			clubsQueen = ImageIO.read(new File("Resources/Card Images/QC.png"));
			clubsKing = ImageIO.read(new File("Resources/Card Images/KC.png"));
			
			diamondsAce = ImageIO.read(new File("Resources/Card Images/AD.png"));
			diamondsTwo = ImageIO.read(new File("Resources/Card Images/2D.png"));
			diamondsThree = ImageIO.read(new File("Resources/Card Images/3D.png"));
			diamondsFour = ImageIO.read(new File("Resources/Card Images/4D.png"));
			diamondsFive = ImageIO.read(new File("Resources/Card Images/5D.png"));
			diamondsSix = ImageIO.read(new File("Resources/Card Images/6D.png"));
			diamondsSeven = ImageIO.read(new File("Resources/Card Images/7D.png"));
			diamondsEight = ImageIO.read(new File("Resources/Card Images/8D.png"));
			diamondsNine = ImageIO.read(new File("Resources/Card Images/9D.png"));
			diamondsTen = ImageIO.read(new File("Resources/Card Images/10D.png"));
			diamondsJack = ImageIO.read(new File("Resources/Card Images/JD.png"));
			diamondsQueen = ImageIO.read(new File("Resources/Card Images/QD.png"));
			diamondsKing = ImageIO.read(new File("Resources/Card Images/KD.png"));
			
			spadesAce = ImageIO.read(new File("Resources/Card Images/AS.png"));
			spadesTwo = ImageIO.read(new File("Resources/Card Images/2S.png"));
			spadesThree = ImageIO.read(new File("Resources/Card Images/3S.png"));
			spadesFour = ImageIO.read(new File("Resources/Card Images/4S.png"));
			spadesFive = ImageIO.read(new File("Resources/Card Images/5S.png"));
			spadesSix = ImageIO.read(new File("Resources/Card Images/6S.png"));
			spadesSeven = ImageIO.read(new File("Resources/Card Images/7S.png"));
			spadesEight = ImageIO.read(new File("Resources/Card Images/8S.png"));
			spadesNine = ImageIO.read(new File("Resources/Card Images/9S.png"));
			spadesTen = ImageIO.read(new File("Resources/Card Images/10S.png"));
			spadesJack = ImageIO.read(new File("Resources/Card Images/JS.png"));
			spadesQueen = ImageIO.read(new File("Resources/Card Images/QS.png"));
			spadesKing = ImageIO.read(new File("Resources/Card Images/KS.png"));
			
			heartsAce = ImageIO.read(new File("Resources/Card Images/AH.png"));
			heartsTwo = ImageIO.read(new File("Resources/Card Images/2H.png"));
			heartsThree = ImageIO.read(new File("Resources/Card Images/3H.png"));
			heartsFour = ImageIO.read(new File("Resources/Card Images/4H.png"));
			heartsFive = ImageIO.read(new File("Resources/Card Images/5H.png"));
			heartsSix = ImageIO.read(new File("Resources/Card Images/6H.png"));
			heartsSeven = ImageIO.read(new File("Resources/Card Images/7H.png"));
			heartsEight = ImageIO.read(new File("Resources/Card Images/8H.png"));
			heartsNine = ImageIO.read(new File("Resources/Card Images/9H.png"));
			heartsTen = ImageIO.read(new File("Resources/Card Images/10H.png"));
			heartsJack = ImageIO.read(new File("Resources/Card Images/JH.png"));
			heartsQueen = ImageIO.read(new File("Resources/Card Images/QH.png"));
			heartsKing = ImageIO.read(new File("Resources/Card Images/KH.png"));
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		idToImageMap.put(0, clubsAce);
		idToImageMap.put(1, clubsTwo);
		idToImageMap.put(2, clubsThree);
		idToImageMap.put(3, clubsFour);
		idToImageMap.put(4, clubsFive);
		idToImageMap.put(5, clubsSix);
		idToImageMap.put(6, clubsSeven);
		idToImageMap.put(7, clubsEight);
		idToImageMap.put(8, clubsNine);
		idToImageMap.put(9, clubsTen);
		idToImageMap.put(10, clubsJack);
		idToImageMap.put(11, clubsQueen);
		idToImageMap.put(12, clubsKing);
		
		idToImageMap.put(13, diamondsAce);
		idToImageMap.put(14, diamondsTwo);
		idToImageMap.put(15, diamondsThree);
		idToImageMap.put(16, diamondsFour);
		idToImageMap.put(17, diamondsFive);
		idToImageMap.put(18, diamondsSix);
		idToImageMap.put(19, diamondsSeven);
		idToImageMap.put(20, diamondsEight);
		idToImageMap.put(21, diamondsNine);
		idToImageMap.put(22, diamondsTen);
		idToImageMap.put(23, diamondsJack);
		idToImageMap.put(24, diamondsQueen);
		idToImageMap.put(25, diamondsKing);
		
		idToImageMap.put(26, spadesAce);
		idToImageMap.put(27, spadesTwo);
		idToImageMap.put(28, spadesThree);
		idToImageMap.put(29, spadesFour);
		idToImageMap.put(30, spadesFive);
		idToImageMap.put(31, spadesSix);
		idToImageMap.put(32, spadesSeven);
		idToImageMap.put(33, spadesEight);
		idToImageMap.put(34, spadesNine);
		idToImageMap.put(35, spadesTen);
		idToImageMap.put(36, spadesJack);
		idToImageMap.put(37, spadesQueen);
		idToImageMap.put(38, spadesKing);
		
		idToImageMap.put(39, heartsAce);
		idToImageMap.put(40, heartsTwo);
		idToImageMap.put(41, heartsThree);
		idToImageMap.put(42, heartsFour);
		idToImageMap.put(43, heartsFive);
		idToImageMap.put(44, heartsSix);
		idToImageMap.put(45, heartsSeven);
		idToImageMap.put(46, heartsEight);
		idToImageMap.put(47, heartsNine);
		idToImageMap.put(48, heartsTen);
		idToImageMap.put(49, heartsJack);
		idToImageMap.put(50, heartsQueen);
		idToImageMap.put(51, heartsKing);
		
	}
	
	/**
	 * Ritorna una versione non modificabile della mappa idToImageMap.
	 * @return Una versione non modificabile della mappa idToImageMap.
	 */
	public Map<Integer, Image> getIdToImageMap() {
		return Collections.unmodifiableMap(idToImageMap);
	}

}


