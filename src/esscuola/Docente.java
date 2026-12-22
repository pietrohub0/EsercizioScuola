package esscuola;

public class Docente extends Persona {
	private String materia;
	
	private static String[] Materie_Valide = {"Italiano", "Matematica", "Scienze", "Storia", "Geografia", "Educazione Fisica", "Inglese", "Religione", "Musica", "Arte"};
	
	public Docente(String nome, String cognome, int annoNascita, String materia) {
		setNome(nome);
		setCognome(cognome);
		setAnnoNascita(annoNascita);
		
		if (MateriaValida(materia)) {
			this.materia = materia;
		} else {
			this.materia = "Italiano";
		}
		
	}
	
	@Override public int getEtaMinima() {
		return 30;
	}
	@Override public int getEtaMassima() {
		return 60;
	}
	
	public static boolean MateriaValida(String m) {
		if (m == null) return false;
		
		for (int i = 0; i < Materie_Valide.length; i++) {
			if (Materie_Valide[i].equalsIgnoreCase(m)) {
				return true;
			}
		}
		return false;
	}
	
	public String getMateria() {
		return materia;
	}
	
	@Override public String toString() {
		return getNome() + " " + getCognome() + " - Nato nel " + getAnnoNascita() + " - Materia " + materia;
	}
}
