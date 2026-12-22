package esscuola;

public class SocioClub implements Certificato {
	private String nome;
	private String cognome;
	private int annoCertificato;
	private String cognomeMedico;
	
	public SocioClub(String nome, String cognome, int annoCertificato, String cognomeMedico) {
		this.nome = nome;
		this.cognome = cognome;
		this.annoCertificato = annoCertificato;
		this.cognomeMedico = cognomeMedico;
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
	
	public String getNome() {
		return nome;
	}
	
	public String getCognome() {
		return cognome;
	}
	
	@Override public String toString() {
		return getNome() + " " + getCognome() + " - Cert " + getAnnoCertificato() + " Medico: " + cognomeMedico;
	}
}