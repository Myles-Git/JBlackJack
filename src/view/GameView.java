package view;

import java.util.Observable;
import java.util.Observer;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import model.ModelManager;

/**
 * Questa classe rappresenta la finestra principale dove verrà mostrata la grafica del gioco.
 */
@SuppressWarnings("deprecation")
public class GameView extends JFrame implements Observer{
	
	private static GameView instance;
	/**
	 * Un'istanza della classe GamePanel.
	 */
	private GamePanel gp;
	/**
	 * Un'istanza della classe AnimationPanel.
	 */
	private AnimationPanel ap;
	/**
	 * Un'istanza della classe MenuPanel.
	 */
	private MenuPanel mp;
	/**
	 * Una finestra di dialogo con opzioni per scegliere se fare Hit o Stay.
	 */
	public JOptionPane hitOrStayDialog;
	/**
	 * L' array di stringhe contente le opzioni per fare Hit o Stay.
	 */
	public String[] hitOrStayOptions;
	/**
	 * Una finestra di dialogo per mostrare i risultati a fine partita.
	 */
	public JOptionPane winOrLoose;
	/**
	 * Una finestra di dialogo con opzioni per impostare la scommessa dello humanPlayer.
	 */
	public JOptionPane setTheBet;
	/**
	 * L' array di stringhe contente le opzioni per impostare la scommessa dello humanPlayer.
	 */
	public String[] betOptions;
	/**
	 * Una finestra di dialogo con opzioni per decidere cosa fare a fine partita.
	 */
	public JOptionPane playAgain;
	/**
	 * L' array di stringhe contente le opzioni per decidere cosa fare a fine partita.
	 */
	public String[] playAgainOptions;
	/**
	 * Una finestra di dialogo per segnalare il game over dovuto alla fine dei soldi disponibili dello humanPlayer.
	 */
	public JOptionPane loseAllMoney;
	
	/**
	 * Se non esiste una istanza della classe GameView questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di GameView.
	 */
	public static GameView getInstance() {
		if(instance == null) instance = new GameView();
		return instance;
	}

	/**
	 * Costruttore privato per ottenere una unica istanza di GameView tramite il metodo getIstance.
	 * Nomina la finestra "JBlackJack".
	 * Imposta il layout a null per posizionare liberamente le immagini.
	 * Assegna alle varie finestre di dialogo una istanza delle relative classi.
	 * Definisce le opzioni delle varie finestre di dialogo.
	 * Imposta le dimensioni della finestra del menu.
	 * Aggiunge la finestra del menu alla GameView.
	 * Imposta le dimensione della GameView.
	 * La posiziona al centro dello schermo.
	 * Definisce che l' applicazione viene chiusa con la chiusura della finestra della GameView.
	 */
	private GameView() {
		
		super("JBlackJack");
		
		setLayout(null);

		mp = MenuPanel.getInstance();
		hitOrStayDialog = new JOptionPane();
		winOrLoose = new JOptionPane();
		setTheBet = new JOptionPane();
		playAgain = new JOptionPane();
		loseAllMoney = new JOptionPane();
		
		hitOrStayOptions = new String[2];
		hitOrStayOptions[0] = "Hit";
		hitOrStayOptions[1] = "Stay";
		
		betOptions = new String[3];
		betOptions[0] = "+";
		betOptions[1] = "-";
		betOptions[2] = "Done";
		
		playAgainOptions = new String[3];
		playAgainOptions[0] = "Yes";
		playAgainOptions[1] = "Exit";
		playAgainOptions[2] = "Go To Menu";
		
		
		mp.setBounds(0, 0, 1920, 1080);
		add(mp);

		setSize(1920, 1080);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}
	
	/**
	 * Crea un GamePanel e lo assegna al campo gp.
	 * Imposta le sue dimensioni.
	 * Lo aggiunge alla GameView.
	 * Ridisegna la GameView.
	 */
	public void createGamePanel() {
		gp = new GamePanel();
		gp.setBounds(0, 0, 1920, 1080);
		add(gp);
		this.repaint();
	}
	
	/**
	 * Crea un AnimationPanel e lo assegna al campo ap.
	 * Imposta le sue dimensioni.
	 * Lo aggiunge alla GameView.
	 */
	public void createAnimationPanel() {
		ap = new AnimationPanel();
		ap.setBounds(775, 600, 350, 110);
		add(ap);
	}
	
	/**
	 * Rimuove il GamePanel.
	 */
	public void removeGamePanel() {
		if(gp != null)this.remove(gp);
	}
	
	/**
	 * Ritorna l' istanza del pannello del menu.
	 * @return L' istanza del pannello del menu.
	 */
	public MenuPanel getMenuPanel() {
		return mp;
	}
	
	/**
	 * Gestisce le operazioni da fare quando viene ricevuta una notifica dal ModelManager.
	 */
	@Override
	public void update(Observable o, Object arg) {

		if(!ModelManager.getInstance().getGameIsOver()) {//se la partita è in corso 
			this.createAnimationPanel();//crea un pannello di animazione
			if(arg != null) {
				String name = (String)arg;//Downcasting a String dell' Object inviato con la notifica.
				ap.setReceivingPlayer(name);
			}
			ap.repaint();
			AudioManager.getInstance().play("resources/Audio/laser 3.wav");	
			try {
				Thread.sleep(1200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			this.remove(ap);//a fine animazione l' animation panel viene rimosso
		}

		if(gp != null) {//se il game panel non è null
			gp.repaint();//ridisegna il game panel
			if(!ModelManager.getInstance().getGameIsOver()) AudioManager.getInstance().play("resources/Audio/laser 1.wav");//se la partita non è finita riproduce il suono della carta consegnata
			
			if(ModelManager.getInstance().getGameIsOver() && ModelManager.getInstance().humanPlayerInfo.hasWon()) AudioManager.getInstance().play("resources/Audio/win.wav");//se la partita è finita e lo human pplayer ha vinto riproduce il suono della vittoria
			else if(ModelManager.getInstance().getGameIsOver() && !ModelManager.getInstance().humanPlayerInfo.hasWon()) AudioManager.getInstance().play("resources/Audio/loose.wav");//se la partita è finita e lo human pplayer ha perso riproduce il suono della sconfitta
		}	

	}

}

