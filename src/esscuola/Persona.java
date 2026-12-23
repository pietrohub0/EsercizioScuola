package esscuola;

public abstract class Persona {

    private String nome;
    private String cognome;
    protected int annoNascita;

    public Persona(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public abstract int getAnnoNascita();

    public abstract void setAnnoNascita(int annoNascita);

    public boolean annoNascitaValido() {
        int eta = 2026 - getAnnoNascita();
        return eta >= getEtaMinima() && eta <= getEtaMassima();
    }

    public abstract int getEtaMinima();

    public abstract int getEtaMassima();
}