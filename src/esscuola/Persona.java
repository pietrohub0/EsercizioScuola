package esscuola;

public abstract class Persona {
	private String nome;
	private String cognome;
	private int annoNascita;
	private int etaMinima;
	private int etaMassima;
	
	public Persona() {}
	
	public Persona(String nome, String cognome, int annoNascita) {
		setNome(nome);
		setCognome(cognome);
		this.annoNascita = annoNascita;
	}
	
	public boolean annoNascitaValido() {
		int eta = 2026 - annoNascita;
		return eta >= etaMinima && eta <= etaMassima;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getCognome() {
		return cognome;
	}
	
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	
	public int getAnnoNascita() {
		return annoNascita;
	}
	
	protected void setAnnoNascita(int annoNascita) {
		this.annoNascita = annoNascita;
	}
	
	public abstract int getEtaMinima();
	public abstract int getEtaMassima();
}
