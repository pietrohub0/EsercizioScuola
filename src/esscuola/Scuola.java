package esscuola;

import java.util.ArrayList;
import java.util.Scanner;

public class Scuola {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Studente> studenti = new ArrayList<>();
        ArrayList<Docente> docenti = new ArrayList<>();
        ArrayList<SocioClub> soci = new ArrayList<>();

        int scelta;

        do {

            System.out.println("\n--- MENU SCUOLA ---");
            System.out.println("1. Inserisci studente");
            System.out.println("2. Inserisci docente");
            System.out.println("3. Inserisci socio club");
            System.out.println("4. Visualizza studenti");
            System.out.println("5. Visualizza docenti");
            System.out.println("6. Visualizza soci club");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            scelta = input.nextInt();

            switch (scelta) {

                case 1:

                    input.nextLine();

                    System.out.print("Nome studente: ");
                    String nome = input.nextLine();

                    System.out.print("Cognome studente: ");
                    String cognome = input.nextLine();

                    System.out.print("Anno di nascita: ");
                    int anno = input.nextInt();

                    int eta = 2026 - anno;

                    if (eta < 6 || eta > 13) {
                        System.out.println("Età non valida. Inserimento annullato.");
                        break;
                    }

                    int classe;

                    do {
                        System.out.print("Classe (da 1 a 5): ");
                        classe = input.nextInt();

                        if (classe < 1 || classe > 5) {
                            System.out.println("Classe non valida. Riprova.");
                        }

                    } while (classe < 1 || classe > 5);

                    String sezione;

                    do {
                        System.out.print("Sezione (A, B, C, D): ");
                        sezione = input.next().toUpperCase();

                        if (!sezione.equals("A") &&
                            !sezione.equals("B") &&
                            !sezione.equals("C") &&
                            !sezione.equals("D")) {

                            System.out.println("Sezione non valida. Riprova.");
                        }

                    } while (!sezione.equals("A") &&
                             !sezione.equals("B") &&
                             !sezione.equals("C") &&
                             !sezione.equals("D"));

                    int annoCertificato;

                    do {
                        System.out.print("Anno certificato: ");
                        annoCertificato = input.nextInt();

                        if (annoCertificato <= 2023) {
                            System.out.println("Certificato scaduto. Inserire un certificato valido.");
                        }

                    } while (annoCertificato <= 2023);

                    input.nextLine();

                    System.out.print("Cognome medico: ");
                    String medico = input.nextLine();

                    Studente s = new Studente(nome, cognome, anno, classe, sezione, annoCertificato, medico);

                    studenti.add(s);

                    System.out.println("Studente inserito correttamente.");

                    break;

                case 2:

                    input.nextLine();

                    System.out.print("Nome docente: ");
                    String nomeDocente = input.nextLine();

                    System.out.print("Cognome docente: ");
                    String cognomeDocente = input.nextLine();

                    System.out.print("Anno di nascita: ");
                    int annoDocente = input.nextInt();

                    int etaDocente = 2026 - annoDocente;

                    if (etaDocente < 30 || etaDocente > 60) {
                        System.out.println("Età non valida. Inserimento annullato.");
                        break;
                    }

                    System.out.println("\n--- MATERIE ---");
                    System.out.println("1. Italiano");
                    System.out.println("2. Matematica");
                    System.out.println("3. Scienze");
                    System.out.println("4. Storia");
                    System.out.println("5. Geografia");
                    System.out.println("6. Educazione Fisica");
                    System.out.println("7. Inglese");
                    System.out.println("8. Religione");
                    System.out.println("9. Musica");
                    System.out.println("10. Arte");

                    System.out.print("Scegli materia: ");
                    int sceltaMateria = input.nextInt();

                    String mat = "";

                    switch (sceltaMateria) {

                        case 1:
                            mat = "Italiano";
                            break;

                        case 2:
                            mat = "Matematica";
                            break;

                        case 3:
                            mat = "Scienze";
                            break;

                        case 4:
                            mat = "Storia";
                            break;

                        case 5:
                            mat = "Geografia";
                            break;

                        case 6:
                            mat = "Educazione Fisica";
                            break;

                        case 7:
                            mat = "Inglese";
                            break;

                        case 8:
                            mat = "Religione";
                            break;

                        case 9:
                            mat = "Musica";
                            break;

                        case 10:
                            mat = "Arte";
                            break;

                        default:
                            System.out.println("Materia non valida.");
                            break;
                    }

                    if (mat.equals("")) {
                        break;
                    }

                    Docente d = new Docente(nomeDocente, cognomeDocente, annoDocente, mat);

                    docenti.add(d);

                    System.out.println("Docente inserito correttamente.");

                    break;

                case 3:

                    input.nextLine();

                    System.out.print("Nome socio: ");
                    String nomeSocio = input.nextLine();

                    System.out.print("Cognome socio: ");
                    String cognomeSocio = input.nextLine();

                    int annoCertificatoSocio;

                    do {
                        System.out.print("Anno certificato: ");
                        annoCertificatoSocio = input.nextInt();

                        if (annoCertificatoSocio <= 2023) {
                            System.out.println("Certificato scaduto. Inserire un certificato valido.");
                        }

                    } while (annoCertificatoSocio <= 2023);

                    input.nextLine();

                    System.out.print("Cognome medico: ");
                    String medicoSocio = input.nextLine();

                    SocioClub socio = new SocioClub(nomeSocio, cognomeSocio, annoCertificatoSocio, medicoSocio);

                    soci.add(socio);

                    System.out.println("Socio inserito correttamente.");

                    break;

                case 4:

                    if (studenti.isEmpty()) {
                        System.out.println("Nessuno studente inserito.");
                    } else {
                        for (Studente studente : studenti) {
                            System.out.println(studente);
                        }
                    }

                    break;

                case 5:

                    if (docenti.isEmpty()) {
                        System.out.println("Nessun docente inserito.");
                    } else {
                        for (Docente docente : docenti) {
                            System.out.println(docente);
                        }
                    }

                    break;

                case 6:

                    if (soci.isEmpty()) {
                        System.out.println("Nessun socio club inserito.");
                    } else {
                        for (SocioClub socioClub : soci) {
                            System.out.println(socioClub);
                        }
                    }

                    break;

                case 0:

                    System.out.println("Programma terminato.");

                    break;

                default:

                    System.out.println("Scelta non valida.");

                    break;
            }

        } while (scelta != 0);

        input.close();
    }
}