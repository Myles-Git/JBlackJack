package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import model.ModelManager;

/**
 * Questa classe permette di definire e creare un menu per il gioco con i relativi pulsanti per le impostazioni di gioco e la gestione del profilo utente.
 */
public class MenuPanel extends JPanel{

	private static MenuPanel instance;
	
	private JButton play;
	private JTextField textNickname;
	private JButton saveProfile;
	private JButton loadProfile;
	private JButton exit;
	/**
	 * File chooser per le finestra di caricamento e salvataggio.
	 */
	private JFileChooser fileChooser;
	/**
	 * Area di testo per modificare il nome del profilo utente caricato.
	 */
	private JTextField changeNicknameTextField;
	private JButton resetWins;
	private JButton resetLosses;
	private JButton resetGames;
	private JButton resetLevel;
	/**
	 * La finestra di dialogo che indica come cambiare l' avatar dl profilo utente caricato.
	 */
	private JOptionPane messageChangeAvatar;
	private JButton changeAvatar;
	/**
	 * Bottone per applicare il salvataggio dei cambiamenti del profilo utente.
	 */
	private JButton saveChanges;
	
	private ButtonGroup buttonGroupPlayers;
	private JRadioButton onePlayerButton;
	private JRadioButton twoPlayersButton;
	private JRadioButton threePlayersButton;
	private JRadioButton fourPlayersButton;
	
	private ButtonGroup buttonGroupAvatar;
	private JRadioButton avatar1Button;
	private JRadioButton avatar2Button;
	private JRadioButton avatar3Button;
	private JRadioButton avatar4Button;
	
	/**
	 * L' immagine di sfondo del menu.
	 */
	private Image bg_menu;
	private Image avatarGufo;
	private Image avatarUccello;
	private Image avatarLeopardo;
	private Image avatarGallo;
	
	/**
	 * Il valore int rappresentante il bottone dell' avatar che è selezionato.
	 */
	private int selectedAvatarId;
	/**
	 * Il valore booleano che indica se è stato premuto il bottone "Reset Played Games".
	 */
	private boolean clickedOnResetPlayedGames;
	/**
	 * Il valore booleano che indica se è stato premuto il bottone "Reset Level".
	 */
	private boolean clickedOnResetLevel;
	/**
	 * Il valore booleano che indica se è stato premuto il bottone "Reset Wins".
	 */
	private boolean clickedOnResetWins;
	/**
	 * Il valore booleano che indica se è stato premuto il bottone "Reset Losses".
	 */
	private boolean clickedOnResetLosses;
	
	/**
	 * Se non esiste una istanza della classe MenuPanel questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di MenuPanel.
	 */
	public static MenuPanel getInstance() {
		if(instance == null) instance = new MenuPanel();
		return instance;
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza di Menupanel tramite il metodo getIstance.
	 * Imposta il layout a null per poter posizionare liberamente le immagini e le stringhe.
	 * Assegna ai campi di tipo Image le relative immagini.
	 * Assegna ai campi rappresentatnti bottoni, text field e messaggi i corrispettvi componenti e contenitori.
	 * Imposta le dimensioni e aggiunge tutti i componenti e contenitori al Menupanel.
	 */
	private MenuPanel() {
		
		setLayout(null);

		try {
			bg_menu = ImageIO.read(new File("Resources/Background Images/Background_Menu.jpg"));
			avatarGufo = ImageIO.read(new File("Resources/Avatar Images/avatarGufo.png"));
			avatarUccello = ImageIO.read(new File("Resources/Avatar Images/avatarUccello.png"));
			avatarLeopardo = ImageIO.read(new File("Resources/Avatar Images/avatarLeopardo.png"));
			avatarGallo = ImageIO.read(new File("Resources/Avatar Images/avatarGallo.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		play = new JButton("Play!");
		loadProfile = new JButton("Load Profile");
		saveProfile = new JButton("Save Profile");
		textNickname = new JTextField();
		textNickname.setPreferredSize(new Dimension(100, 40));
		exit = new JButton("Exit");
		
		changeNicknameTextField = new JTextField();
		resetWins = new JButton("Reset Wins");
		saveChanges = new JButton("Save Changes");
		resetLosses = new JButton("Reset Losses");
		resetGames = new JButton("Reset Played Games");
		resetLevel = new JButton("Reset Level");
		fileChooser = new JFileChooser();
		fileChooser.addChoosableFileFilter(new FileFilterProfile());
		fileChooser.setAcceptAllFileFilterUsed(false);
		fileChooser.setCurrentDirectory(new File("/Users/milomoriconi/eclipse-workspace/JBlackJack/Resources/Profiles"));//Viene aperta di default la cartella dedicata ai profili nelle risorse del gioco
		changeAvatar = new JButton("Change Avatar");
		messageChangeAvatar = new JOptionPane();
		
		buttonGroupAvatar = new ButtonGroup();
		avatar1Button = new JRadioButton();
		avatar2Button = new JRadioButton();
		avatar3Button = new JRadioButton();
		avatar4Button = new JRadioButton();
		buttonGroupAvatar.add(avatar1Button);
		buttonGroupAvatar.add(avatar2Button);
		buttonGroupAvatar.add(avatar3Button);
		buttonGroupAvatar.add(avatar4Button);
		
		buttonGroupPlayers = new ButtonGroup();
		onePlayerButton= new JRadioButton();
		twoPlayersButton = new JRadioButton();
		threePlayersButton = new JRadioButton();
		fourPlayersButton = new JRadioButton();
		buttonGroupPlayers.add(onePlayerButton);
		buttonGroupPlayers.add(twoPlayersButton);
		buttonGroupPlayers.add(threePlayersButton);
		buttonGroupPlayers.add(fourPlayersButton);
		
		play.setBounds(500, 870, 200, 80);
		loadProfile.setBounds(250, 870, 200, 80);
		saveProfile.setBounds(250, 650, 100, 40);
		textNickname.setBounds(250, 250, 200, 30);
		exit.setBounds(250, 990, 100, 40);
		
		avatar1Button.setBounds(250, 340, 200, 100);
		avatar2Button.setBounds(250, 410, 200, 100);
		avatar3Button.setBounds(250, 480, 200, 100);
		avatar4Button.setBounds(250, 550, 200, 100);
		
		onePlayerButton.setBounds(440, 820, 50, 30);
		twoPlayersButton.setBounds(490, 820, 50, 30);
		threePlayersButton.setBounds(540, 820, 50, 30);
		fourPlayersButton.setBounds(590, 820, 50, 30);
		
		changeNicknameTextField.setBounds(870, 250, 200, 40);
		resetWins.setBounds(870, 300, 200, 40);
		resetLosses.setBounds(870, 350, 200, 40);
		resetGames.setBounds(870, 400, 200, 40);
		resetLevel.setBounds(870, 450, 200, 40);
		changeAvatar.setBounds(870, 500, 200, 40);
		saveChanges.setBounds(870, 570, 200, 40);
			
		add(play);
		add(loadProfile);
		add(saveProfile);
		add(textNickname);
		add(exit);

		add(avatar1Button);
		add(avatar2Button);
		add(avatar3Button);
		add(avatar4Button);
		
		add(onePlayerButton);
		add(twoPlayersButton);
		add(threePlayersButton);
		add(fourPlayersButton);
		
		add(changeNicknameTextField);
		add(saveChanges);
		add(resetWins);
		add(resetLosses);
		add(resetGames);
		add(resetLevel);
		add(changeAvatar);
	}
	
	/**
	 * Ritorna il file selezionato.
	 * @return Il file selezionato.
	 */
	public File getSelectedFile() {
		return fileChooser.getSelectedFile();
	}
	
	/**
	 * Mostra la finestra per il salavataggio di un profilo utente.
	 * @param c Il componente dove viene aperta la finestra di salvataggio.
	 * @return Un int rappresentante se è stato selezionato il file (ritorna 0) o annullato il salvataggio(non ritorna 0).
	 */
	public int showSaveDialog(Component c) {
		return fileChooser.showSaveDialog(c);
	}
	
	/**
	 * Mostra la finestra per il caricamento di un profilo utente.
	 * @param c Il componente dove viene aperta la finestra di caricamento.
	 * @return Un int rappresentante se è stato cliccato apri (ritorna 0) o annullato il caricamento(non ritorna 0).
	 */
	public int showLoadDialog(Component c) {
		return fileChooser.showOpenDialog(c);
	}
	
	/**
	 * Definisce se è stato premuto il bottone "Reset Played Games".
	 * @return Il valore booleano true se è stato premuto il bottone "Reset Played Games", altrimenti il valore booleano false;
	 */
	public boolean isResetPlayedGamesSelected() {
		return clickedOnResetPlayedGames;
	}
	
	/**
	 * Permette di definire se è stato premuto o meno il bottone "Reset Played Games" in base al valore booleano passato in input al metodo.
	 * @param isClicked Il valore booleano relativo al fatto se il bottone sia stato premuto o meno.
	 * @return Il valore booleano true se è stato definito che il bottone è stato premuto, altrimenti il valore booleano false;
	 */
	public boolean resetPlayedGamesSelected(boolean isClicked) {
		if(isClicked) {
			this.clickedOnResetPlayedGames = true;
			return true;
		}
		return false;
	}

	/**
	 * Definisce se è stato premuto il bottone "Reset Level".
	 * @return Il valore booleano true se è stato premuto il bottone "Reset Level", altrimenti il valore booleano false;
	 */
	public boolean isResetLevelSelected() {
		return clickedOnResetLevel;
	}

	/**
	 * Permette di definire se è stato premuto o meno il bottone "Reset Level" in base al valore booleano passato in input al metodo.
	 * @param isClicked Il valore booleano relativo al fatto se il bottone sia stato premuto o meno.
	 * @return Il valore booleano true se è stato definito che il bottone è stato premuto, altrimenti il valore booleano false;
	 */
	public boolean resetLevelSelected(boolean isClicked) {
		if(isClicked) {
			this.clickedOnResetLevel = true;
			return true;
		}
		return false;
	}
	
	/**
	 * Definisce se è stato premuto il bottone "Reset Wins".
	 * @return Il valore booleano true se è stato premuto il bottone "Reset Wins", altrimenti il valore booleano false;
	 */
	public boolean isResetWinsSelected() {
		return clickedOnResetWins;
	}
	
	/**
	 * Permette di definire se è stato premuto o meno il bottone "Reset Wins" in base al valore booleano passato in input al metodo.
	 * @param isClicked Il valore booleano relativo al fatto se il bottone sia stato premuto o meno.
	 * @return Il valore booleano true se è stato definito che il bottone è stato premuto, altrimenti il valore booleano false;
	 */
	public boolean resetWinsSelected(boolean isClicked) {
		if(isClicked) {
			this.clickedOnResetWins = true;
			return true;
		}
		return false;
	}
	
	/**
	 * Definisce se è stato premuto il bottone "Reset Losses".
	 * @return Il valore booleano true se è stato premuto il bottone "Reset Losses", altrimenti il valore booleano false;
	 */
	public boolean isResetLossesSelected() {
		return clickedOnResetLosses;
	}

	/**
	 * Permette di definire se è stato premuto o meno il bottone "Reset Losses" in base al valore booleano passato in input al metodo.
	 * @param isClicked Il valore booleano relativo al fatto se il bottone sia stato premuto o meno.
	 * @return Il valore booleano true se è stato definito che il bottone è stato premuto, altrimenti il valore booleano false;
	 */
	public boolean resetLossesSelected(boolean isClicked) {
		if(isClicked) {
			this.clickedOnResetLosses = true;
			return true;
		}
		return false;
	}
	
	/**
	 * Ritorna la stringa rappresentante ciò che è stato digitato nell' area di testo "Nickname" nel menu.
	 * @return La stringa rappresentante ciò che è stato digitato nell' area di testo "Nickname" nel menu.
	 */
	public String getNickname() {
		return textNickname.getText();
	}
	
	/**
	 * Ritorna la stringa rappresentante ciò che è stato digitato nell' area di testo "New Nickname" nel menu.
	 * @return La stringa rappresentante ciò che è stato digitato nell' area di testo "New Nickname" nel menu.
	 */
	public String getNewNickname() {
		return changeNicknameTextField.getText();
	}
	
	/**
	 * Pulisce le aree di testo nel menu. 
	 */
	public void resetText() {
		textNickname.setText("");
		changeNicknameTextField.setText("");
	}
	
	/**
	 * Ritorna il numero relativo al bottone selezionato per la scelta dell' avatar.
	 * @return Il valore int relativo al bottone selezionato per la scelta dell' avatar.
	 */
	public int getSelectedAvatarId() {
		return selectedAvatarId;
	}

	/**
	 * Permette di impostare il numero rappresentante il bottone dell' avatar che è selezionato.
	 * Se il numero non è valido non viene impostato l' avatar.
	 * @param selectedAvatarId Il valore int rappresentante il bottone dell' avatar che è selezionato.
	 */
	public void setSelectedAvatarId(int selectedAvatarId) {
		if(selectedAvatarId > 0 && selectedAvatarId <= 4)this.selectedAvatarId = selectedAvatarId;
		else this.selectedAvatarId = 0;
	}
	
	/**
	 * Aggiunge al bottone play un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone play.
	 */
	public void addPlayActionListener(ActionListener al) {
		play.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone loadProfile un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone loadProfile.
	 */
	public void addLoadProfileActionListener(ActionListener al) {
		loadProfile.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone saveProfile un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone saveProfile.
	 */
	public void addSaveProfileActionListener(ActionListener al) {
		saveProfile.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone avatar1Button un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone avatar1Button.
	 */
	public void addRadioButton1ActionListener(ActionListener al) {
		avatar1Button.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone avatar2Button un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone avatar2Button.
	 */
	public void addRadioButton2ActionListener(ActionListener al) {
		avatar2Button.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone avatar3Button un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone avatar3Button.
	 */
	public void addRadioButton3ActionListener(ActionListener al) {
		avatar3Button.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone avatar4Button un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone avatar4Button.
	 */
	public void addRadioButton4ActionListener(ActionListener al) {
		avatar4Button.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone onePlayerButton un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone onePlayerButton.
	 */
	public void addOnePlayerActionListener(ActionListener al) {
		onePlayerButton.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone twoPlayersButton un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone twoPlayersButton.
	 */
	public void addTwoPlayersActionListener(ActionListener al) {
		twoPlayersButton.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone threePlayersButton un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone threePlayersButton.
	 */
	public void addThreePlayersActionListener(ActionListener al) {
		threePlayersButton.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone fourPlayersButton un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone fourPlayersButton.
	 */
	public void addFourPlayersActionListener(ActionListener al) {
		fourPlayersButton.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone saveChanges un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone saveChanges.
	 */
	public void addSaveChangesActionListener(ActionListener al) {
		saveChanges.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone resetWins un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone resetWins.
	 */
	public void addResetWinsActionListener(ActionListener al) {
		resetWins.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone resetLosses un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone resetLosses.
	 */
	public void addResetLossesActionListener(ActionListener al) {
		resetLosses.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone resetGames un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone resetGames.
	 */
	public void addResetGamesActionListener(ActionListener al) {
		resetGames.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone resetLevel un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone resetLevel.
	 */
	public void addResetLevelActionListener(ActionListener al) {
		resetLevel.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone changeAvatar un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone changeAvatar.
	 */
	public void addChangeAvatarActionListener(ActionListener al) {
		changeAvatar.addActionListener(al);
	}
	
	/**
	 * Aggiunge al bottone exit un ActionListener.
	 * @param al L' ActionListener da far eseguire al bottone exit.
	 */
	public void addExitActionListener(ActionListener al) {
		exit.addActionListener(al);
	}
	
	/**
	 * Ritorna la finestra di dialogo per informare su come cambiare avatar.
	 * @return La finestra di dialogo per informare su come cambiare avatar.
	 */
	public JOptionPane getMessageChangeAvatar() {
		return messageChangeAvatar;
	}

	/**
	 * Disegna lo sfondo.
	 * Disegna le immagini degli avatar vicino ai relativi bottoni che ne rappresentano la scelta.
	 * Disegna i rettangoli e le stringhe al loro interno rappresentati le informazioni e le impostazioni per il gioco.
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		
		g2.drawImage(bg_menu, 0, 0, this);
		g2.drawImage(avatarGufo, 300, 360, this);
		g2.drawImage(avatarUccello, 300, 430, this);
		g2.drawImage(avatarLeopardo, 300, 500, this);
		g2.drawImage(avatarGallo, 290, 570, this);
		
		g2.setColor(Color.WHITE);
		g2.setFont(new Font("TimesRoman", Font.PLAIN, 20));
		
		g2.drawRoundRect(230, 170, 250, 530, 50, 50);
		g2.drawLine(230, 210, 480, 210);
		g2.drawString("Profile Creator", 250, 200);
		g2.drawString("Nickname:", 250, 250);
		g2.setFont(new Font("TimesRoman", Font.PLAIN, 14));
		g2.drawString("Max 6 characters", 252, 295);
		g2.setFont(new Font("TimesRoman", Font.PLAIN, 20));
		g2.drawString("Avatar:", 250, 340);
		
		g2.drawRoundRect(500, 170, 330, 530, 50, 50);
		g2.drawLine(500, 210, 830, 210);
		g2.drawString("Loaded Profile", 520, 200);
		g2.drawString("- Nickname:  " + ModelManager.getInstance().humanPlayerInfo.getNickname(), 520, 270);
		g2.drawString("- Wins:  " + ModelManager.getInstance().humanPlayerInfo.getWins(), 520, 320);             
		g2.drawString("- Losses:  " + ModelManager.getInstance().humanPlayerInfo.getLosses(), 520, 370);
		g2.drawString("- Games Played:  " + ModelManager.getInstance().humanPlayerInfo.getPlayedGames(), 520, 420);
		g2.drawString("- Player Level:  " + ModelManager.getInstance().humanPlayerInfo.getLevel(), 520, 470);
		g2.drawString("- Money:  " + ModelManager.getInstance().humanPlayerInfo.getMoney(), 520, 520);
		g2.drawString("- Avatar:  ", 520, 570);
		
		if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 0) {
			g2.drawString("No Avatar Selected", 600, 570);
		}	
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 1) {
			g2.drawImage(avatarGufo, 520, 600, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 2) {
			g2.drawImage(avatarUccello, 520, 600, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 3) {
			g2.drawImage(avatarLeopardo, 520, 600, this);
		}
		else if(ModelManager.getInstance().humanPlayerInfo.getAvatarId() == 4) {
			g2.drawImage(avatarGallo, 520, 600, this);
		}
		
		g2.drawRoundRect(230, 740, 500, 230, 50, 50);
		g2.drawLine(230, 790, 730, 790);
		g2.drawString("Set the number of players, load a profile and play!", 250, 770);
		g2.drawString("Number Of Players:", 250, 840);
		g2.drawString("1", 450, 820);
		g2.drawString("2", 500, 820);
		g2.drawString("3", 550, 820);
		g2.drawString("4", 600, 820);
		
		g2.drawRoundRect(850, 170, 240, 450, 50, 50);
		g2.drawLine(850, 210, 1090, 210);
		g2.drawLine(850, 555, 1090, 555);
		g2.drawString("Profile Manager", 870, 200);
		g2.setFont(new Font("TimesRoman", Font.PLAIN, 14));
		g2.drawString("New Nickname:", 926, 250);

	}

}
