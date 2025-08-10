package view;

import java.io.File;

import javax.swing.filechooser.FileFilter;

/**
 * Questa classe serve a filtrare un determinato tipo di file (.jbjp) per la finestra di caricamento di un profilo utente.
 */
public class FileFilterProfile extends FileFilter{

	@Override
	public boolean accept(File file) {
		
		if(file.isDirectory()) {//Permette di navigare tra le cartelle senza renderle inaccessibili durante la selezione del file.
			return true;
		}
		
		String extension = this.getExtension(file);
		
		if(extension == null) {
			return false;
		}
		
		if(extension.equals("jbjp")) {//se l' estensione è jbjp ritorna true.
			return true;
		}
		
		return false;
		
	}

	@Override
	public String getDescription() {
		return "Profile file (*.jbjp)";
	}
	
	/**
	 * Se un file ha un' estensione la estrae dal suo nome e la ritorna.
	 * @param file Il file da analizzare.
	 * @return La stringa rappresentante l' estensione del file se presente, altrimenti ritorna null.
	 */
	private String getExtension(File file) {
		String extension = null;
		String fileName = file.getName();
		int i = fileName.lastIndexOf(".");
		
		if(i > 0 && i < fileName.length() -1) {//se il punto non è all' inizio o alla fine del fileName
			extension = fileName.substring(i + 1).toLowerCase();
		}		
		return extension;
	}

}
