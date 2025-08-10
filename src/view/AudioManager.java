package view;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
	
/**
 * Questa classe rappresenta e costruisce il gestore audio del gioco.
 */
public class AudioManager {
	
	private static AudioManager instance;
	/**
	 * Rappresenta una clip.
	 */
	private Clip clip;
	/**
	 * Rappresenta una clip per la musica mentre è in corso una partita.
	 */
	private Clip backgroundMusicGame;
	/**
	 * Una stringa rappresentate il percorso per il file della musica della partita.
	 */
	private String backgroundMusicGamePath;
	/**
	 * Rappresenta una clip per la musica del menu del gioco. 
	 */
	private Clip backgroundMusicMenu;
	/**
	 * Una stringa rappresentate il percorso per il file della musica del menu.
	 */
	private String backgroundMusicMenuPath;
	
	/**
	 * Rappresenta una clip per la musica mentre è in corso una partita.
	 */
	private Clip notificationSound;
	/**
	 * Una stringa rappresentate il percorso per il file del suon di notifica.
	 */
	private String notificationSoundPath;
	
	/**
	 * Se non esiste una istanza della classe AudioManager questo metodo ne crea una e la restituisce, 
	 * se invece esiste allora ritorna sempre quella unica e stessa istanza.
	 * @return Ritorna l' istanza di AudioManager.
	 */
	public static AudioManager getInstance() {
		if (instance == null)
		instance = new AudioManager();
		return instance;
	}
	
	/**
	 * Costruttore privato per ottenere una unica istanza di AudioManager tramite il metodo getIstance.
	 * Una istanza di Audiomanager viene costruita in questo modo:
	 * vengono assegnati i percorsi dei file audio ai loro relativi campi.
	 */
	private AudioManager() {
		backgroundMusicGamePath = "resources/Audio/Soft Big Band Jazz Groove.wav";
		backgroundMusicMenuPath = "resources/Audio/Spy Jazz Groove.wav";
		notificationSoundPath = "resources/Audio/notification.wav";
	}
	
	/**
	 * Permette la riproduzione del campione audio relativo al percorso passato passato come parametro.
	 * @param audioSamplePath La stringa rappresentate il percorso del campione audio da riprodurre.
	 */
	public void play(String audioSamplePath) {
		
		try {
			InputStream in = new BufferedInputStream(new FileInputStream(audioSamplePath));
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}

	}
	
	/**
	 * Fa partire la riproduzione del suono di notifica.
	 */
	public void playNotificationSound() {
		
		try {
			InputStream in = new BufferedInputStream(new FileInputStream(notificationSoundPath));
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			notificationSound = AudioSystem.getClip();
			notificationSound.open(audioIn);
			notificationSound.start();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}

	}

	/**
	 * Fa partire la riproduzione della musica del menu.
	 */
	public void playBackgroundMusicMenu() {
		
		try {
			InputStream in = new BufferedInputStream(new FileInputStream(backgroundMusicMenuPath));
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			backgroundMusicMenu = AudioSystem.getClip();
			backgroundMusicMenu.open(audioIn);
			backgroundMusicMenu.start();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}

	}
	
	/**
	 * Se la musica del menu è in riproduzione la ferma.
	 */
	public void stopBackgroundMusicMenu() {
		if(backgroundMusicMenu.isRunning())backgroundMusicMenu.stop();
	}
	
	/**
	 * Fa partire la riproduzione del suono di notifica.
	 */
	public void playBackgroundMusicGame() {
		
		try {
			InputStream in = new BufferedInputStream(new FileInputStream(backgroundMusicGamePath));
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
			backgroundMusicGame = AudioSystem.getClip();
			backgroundMusicGame.open(audioIn);
			backgroundMusicGame.start();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (UnsupportedAudioFileException e1) {
			e1.printStackTrace();
		} catch (LineUnavailableException e1) {
			e1.printStackTrace();
		}

	}
	
	/**
	 * Se la musica della partita è in riproduzione la ferma.
	 */
	public void stopBackgroundMusicGame() {
		if(backgroundMusicGame.isRunning())backgroundMusicGame.stop();
	}
		
		
}
