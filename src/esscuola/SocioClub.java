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

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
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
        return "Socio Club: " + nome +
                " " + cognome +
                " | Anno certificato: " + annoCertificato +
                " | Medico: " + cognomeMedico +
                " | Certificato valido: " + getCertificatoValido();
    }
}