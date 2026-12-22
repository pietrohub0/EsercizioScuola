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
			System.out.println("======= SCUOLA PRIMARIA ========");
			System.out.println("1) Inserisci studente");
			System.out.println("2) Inserisci docente");
			System.out.println("3) Inserisci socio club pallavolo");
			System.out.println("4) Stampa studenti");
			System.out.println("5) Stampa docenti");
			System.out.println("6) Stampa soci club");
			System.out.println("0) Chiudi");
			System.out.println("Scelta: ");
			scelta = input.nextInt();
			input.nextLine();
			
			switch (scelta) {
				case 1:
					System.out.print("Nome: ");
					String ns = input.nextLine();
					
					System.out.print("Cognome: ");
					String cs = input.nextLine();  
					int as;
					do {
						System.out.print("Anno Nascita: ");
						as = input.nextInt();
						if (2026 - as < 6 || 2026 - as > 13) {
							System.out.println("Errore: lo studente deve avere un età compresa tra i 6 e i 13 anni. Rirpova!");
						}
					} while (2026 - as < 6 || 2026 - as > 13);
					
					int cl;
					do {
						System.out.print("Classe (1-5): ");
						cl = input.nextInt();
						if (cl < 1 || cl > 5) {
							System.out.println("Errore: La classe deve essere tra la 1° e la 5°. Riprova!");
						}
					} while (cl < 1 || cl > 5);
					
					char sez;
					do {
						System.out.print("Sezione (A-D): ");
						sez = input.next().charAt(0);
						if (sez < 'A' || sez > 'D') {
							System.out.println("Errore: La sezione deve essere tra la A e la D. Riprova!");
						}
					} while (sez < 'A' || sez > 'D');
					
					int acs;
					do {
						System.out.print("Anno certificato: ");
						acs = input.nextInt();
						input.nextLine();
						if (acs < 2024) {
							System.out.println("Errore: Certificato scaduto! deve essere del 2024 o dopo. Riprova!");
						}
					} while(acs < 2024);
					
					System.out.print("Cognome medico: ");
					String ms = input.nextLine();
					
					Studente s = new Studente(ns, cs, as, cl, sez, acs, ms);
			
					System.out.println("Studente inserito con successo! Matricola: " + s.getMatricola());
					
					studenti.add(s);
					break;
					
				case 2:
					System.out.print("Nome: ");
					String nd = input.nextLine();
					
					System.out.print("Cognome: ");
					String cd = input.nextLine();
					
					int ad;
					do {
						System.out.print("Anno di nascita: ");
						ad = input.nextInt();
						input.nextLine();
						if (2026 - ad < 22 || 2026 - ad > 67) {
							System.out.println("Errore: Il docente deve avere un età compresa tra i 30 e i 60 anni. Rirpova!");
						}
					} while (2026 - ad < 22 || 2026 - ad > 67);
					
					String mat;
					do {
						System.out.print("Materia: ");
						mat = input.nextLine();
						if(!Docente.MateriaValida(mat)) {
							System.out.println("Materia non valida per la primaria. Riprova!");
						}
					} while (!Docente.MateriaValida(mat));
					
					Docente d = new Docente(nd, cd, ad, mat);
					
					System.out.println("Docente inserito con successo!");
					
					docenti.add(d);
					break;
					
				case 3:
					System.out.print("Nome: ");
					String nso = input.nextLine();
					
					System.out.print("Cognome: ");
					String cso = input.nextLine();
					
					System.out.print("Anno certificato: ");
					int acso = input.nextInt();
					input.nextLine();
					
					System.out.print("Cognome medico: ");
					String mso = input.nextLine();
					
					SocioClub so = new SocioClub(nso, cso, acso, mso);
						System.out.println("Socio inserito con successo!");
					
					soci.add(so);
					break;
					
				case 4:
					System.out.println("======== STUDENTI =======");
					for (int i = 0; i < studenti.size(); i++ ) {
						System.out.println(studenti.get(i));
					}
					break;
				
				case 5: 
					System.out.println("======= DOCENTI ========");
					for (int i = 0; i < docenti.size(); i++) {
						System.out.println(docenti.get(i));
					}
					break;
					
				case 6: 
					System.out.println("======= SOCI CLUB ========");
					for (int i = 0; i < soci.size(); i++) {
						System.out.println(soci.get(i));
					}
					break;
			}
		} while (scelta != 0);
		
		System.out.println("Programma chiuso!");
	}

}