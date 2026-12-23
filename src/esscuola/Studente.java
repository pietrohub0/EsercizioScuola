package esscuola;

public class Studente extends Persona implements Certificato {

    private int classe;
    private String sezione;
    private String matricola;
    private int annoCertificato;
    private String cognomeMedico;

    private static int progressivo = 1;

    public Studente(String nome, String cognome, int annoNascita, int classe, String sezione, int annoCertificato, String cognomeMedico) {
        super(nome, cognome);
        setAnnoNascita(annoNascita);
        this.classe = classe;
        this.sezione = sezione;
        this.annoCertificato = annoCertificato;
        this.cognomeMedico = cognomeMedico;

        this.matricola = String.format("%02d%03d%s", getAnnoNascita() % 100, progressivo, sezione);
        progressivo++;
    }

    @Override
    public int getAnnoNascita() {
        return annoNascita;
    }

    @Override
    public void setAnnoNascita(int annoNascita) {
        this.annoNascita = annoNascita;
    }

    @Override
    public int getEtaMinima() {
        return 6;
    }

    @Override
    public int getEtaMassima() {
        return 13;
    }

    public int getClasse() {
        return classe;
    }

    public String getSezione() {
        return sezione;
    }

    public String getMatricola() {
        return matricola;
    }

    @Override
    public int getAnnoCertificato() {
        return annoCertificato;
    }

    @Override
    public String getCognomeMedico() {
        return cognomeMedico;
    }

    @Override
    public boolean getCertificatoValido() {
        return annoCertificato >= 2024;
    }

    @Override
    public String toString() {
        return "Studente: " + getNome() +
                " " + getCognome() +
                " | Anno nascita: " + getAnnoNascita() +
                " | Classe: " + classe +
                " | Sezione: " + sezione +
                " | Matricola: " + matricola +
                " | Anno certificato: " + annoCertificato +
                " | Medico: " + cognomeMedico +
                " | Certificato valido: " + getCertificatoValido();
    }
}