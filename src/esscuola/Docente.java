package esscuola;

public class Docente extends Persona {

    private String materia;

    public Docente(String nome, String cognome, int annoNascita, String materia) {
        super(nome, cognome);
        setAnnoNascita(annoNascita);

        if (materiaValida(materia)) {
            this.materia = materia;
        } else {
            this.materia = "Italiano";
        }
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
        return 30;
    }

    @Override
    public int getEtaMassima() {
        return 60;
    }

    public String getMateria() {
        return materia;
    }

    public boolean materiaValida(String materia) {

        String[] materie = {
            "Italiano",
            "Matematica",
            "Scienze",
            "Storia",
            "Geografia",
            "Educazione Fisica",
            "Inglese",
            "Religione",
            "Musica",
            "Arte"
        };

        for (int i = 0; i < materie.length; i++) {
            if (materie[i].equalsIgnoreCase(materia)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "Docente: " + getNome() +
                " " + getCognome() +
                " | Anno nascita: " + getAnnoNascita() +
                " | Materia: " + materia;
    }
}