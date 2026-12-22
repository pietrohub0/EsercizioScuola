package esscuola;

public class Studente extends Persona implements Certificato{
	private int classe;
	private char sezione;
	private String matricola;
	private int annoCertificato;
	private String cognomeMedico;
	
	private static int progressivo = 1;
	
	public Studente(String nome, String cognome, int annoNascita, int classe, char sezione, int annoCertificato, String cognomeMedico) {
		setNome(nome);
		setCognome(cognome);
		setAnnoNascita(annoNascita);
		
		
		this.classe = classe;
		this.sezione = sezione;
		this.annoCertificato = annoCertificato;
		this.cognomeMedico = cognomeMedico;
		
		String ultimeDueCifreAnno = "" + (annoNascita % 100);
		
		if(ultimeDueCifreAnno.length() == 1) {
			ultimeDueCifreAnno = "0" + ultimeDueCifreAnno;
		}
		
		String prog = "" + progressivo;
		
		if(progressivo < 10) {
			prog = "00" + progressivo;
		} else if (progressivo >= 10 && progressivo < 100) {
			prog = "0" + progressivo;
		} else if (progressivo >= 100 && progressivo < 1000) {
			prog = "" + progressivo;
		}
		progressivo++;
		
		this.matricola = ultimeDueCifreAnno + prog + this.sezione;
	}
	
	@Override public int getEtaMinima() {
		return 6;
	}
	
	@Override public int getEtaMassima() {
		return 13;
	}
	
	@Override public int getAnnoCertificato() {
		return annoCertificato;
	}
	
	@Override public String getCognomeMedico() {
		return cognomeMedico;
	}
	
	@Override public boolean getCertificatoValido() {
		return annoCertificato >= 2026 - 2;
	}
	
	public int getClasse() {
		return classe;
	}
	
	public char getSezione() {
		return sezione;
	}
	 
	public String getMatricola() {
		return matricola;
	}
	
	@Override public String toString() {
		return getNome() + " " + getCognome() + " - nato nel " + getAnnoNascita() + " - Classe " + classe + sezione + " - Matr. " + matricola + " - Cert " + annoCertificato + " Medico: " + cognomeMedico;
	}
	
}