package scuola;

import java.util.ArrayList;
import java.util.Scanner;

public class Scuola {

	// i setter sono void: se il valore e' sbagliato il campo resta vuoto (null o 0),
	// quindi il ciclo continua a chiederlo finche' il getter non trova un valore
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Studente> studenti = new ArrayList<Studente>();
		ArrayList<Docente> docenti = new ArrayList<Docente>();
		ArrayList<SocioClub> soci = new ArrayList<SocioClub>();
		String scelta;

		do {
			System.out.println();
			System.out.println("1 Inserisci studente");
			System.out.println("2 Inserisci docente");
			System.out.println("3 Inserisci socio del club di pallavolo");
			System.out.println("4 Lista studenti");
			System.out.println("5 Lista docenti");
			System.out.println("6 Lista soci del club");
			System.out.println("7 Chiudi");
			scelta = sc.nextLine();

			switch (scelta) {
			case "1":
				inserisciStudente(sc, studenti);
				break;
			case "2":
				inserisciDocente(sc, docenti);
				break;
			case "3":
				inserisciSocio(sc, soci);
				break;
			case "4":
				stampaStudenti(studenti);
				break;
			case "5":
				stampaDocenti(docenti);
				break;
			case "6":
				stampaSoci(soci);
				break;
			case "7":
				System.out.println("Programma chiuso.");
				break;
			default:
				System.out.println("Scelta non valida.");
			}
		} while (!scelta.equals("7"));

		sc.close();
		System.exit(0);
	}

	// legge un intero e svuota il buffer
	public static int leggiIntero(Scanner sc) {
		int numero = sc.nextInt();
		sc.nextLine();
		return numero;
	}

	public static void inserisciStudente(Scanner sc, ArrayList<Studente> studenti) {
		System.out.println("Anno di nascita dello studente:");
		Studente s = new Studente(leggiIntero(sc));

		if (s.getAnnoNascita() == 0) {
			System.out.println("Iscrizione NON riuscita: lo studente non ha l'eta' per la scuola primaria.");
		} else {
			do {
				System.out.println("Nome:");
				s.setNome(sc.nextLine());
			} while (s.getNome() == null);

			do {
				System.out.println("Cognome:");
				s.setCognome(sc.nextLine());
			} while (s.getCognome() == null);

			do {
				System.out.println("Classe (da 1 a 5):");
				s.setClasse(leggiIntero(sc));
			} while (s.getClasse() == 0);

			do {
				System.out.println("Sezione (A, B, C o D):");
				s.setSezione(sc.nextLine());
			} while (s.getSezione() == null);

			do {
				System.out.println("Anno di rilascio del certificato medico:");
				s.setAnnoCertificato(leggiIntero(sc));
			} while (s.getAnnoCertificato() == 0);

			do {
				System.out.println("Cognome del medico:");
				s.setMedico(sc.nextLine());
			} while (s.getMedico() == null);

			studenti.add(s);
			System.out.println("Iscrizione riuscita, matricola " + s.getMatricola());
		}
	}

	public static void inserisciDocente(Scanner sc, ArrayList<Docente> docenti) {
		System.out.println("Anno di nascita del docente:");
		Docente d = new Docente(leggiIntero(sc));

		if (d.getAnnoNascita() == 0) {
			System.out.println("Assunzione NON riuscita: il docente deve avere tra i 30 e i 60 anni.");
		} else {
			do {
				System.out.println("Nome:");
				d.setNome(sc.nextLine());
			} while (d.getNome() == null);

			do {
				System.out.println("Cognome:");
				d.setCognome(sc.nextLine());
			} while (d.getCognome() == null);

			do {
				System.out.println("Materia (Italiano, Matematica, Inglese, Storia, Geografia, Scienze,");
				System.out.println("Musica, Arte, Educazione fisica, Tecnologia, Religione):");
				d.setMateria(sc.nextLine());
			} while (d.getMateria() == null);

			docenti.add(d);
			System.out.println("Assunzione riuscita.");
		}
	}

	public static void inserisciSocio(Scanner sc, ArrayList<SocioClub> soci) {
		SocioClub socio = new SocioClub();

		do {
			System.out.println("Nome:");
			socio.setNome(sc.nextLine());
		} while (socio.getNome() == null);

		do {
			System.out.println("Cognome:");
			socio.setCognome(sc.nextLine());
		} while (socio.getCognome() == null);

		do {
			System.out.println("Anno di rilascio del certificato medico:");
			socio.setAnnoCertificato(leggiIntero(sc));
		} while (socio.getAnnoCertificato() == 0);

		do {
			System.out.println("Cognome del medico:");
			socio.setMedico(sc.nextLine());
		} while (socio.getMedico() == null);

		soci.add(socio);
		System.out.println("Socio inserito.");
	}

	public static void stampaStudenti(ArrayList<Studente> studenti) {
		if (studenti.size() == 0) {
			System.out.println("Nessuno studente iscritto.");
		}

		for (Studente s : studenti) {
			System.out.println(s.getMatricola() + " - " + s.getNome() + " " + s.getCognome() + ", nato nel "
					+ s.getAnnoNascita() + ", classe " + s.getClasse() + s.getSezione() + ", certificato "
					+ s.getAnnoCertificato() + " (dott. " + s.getMedico() + ")");
		}
	}

	public static void stampaDocenti(ArrayList<Docente> docenti) {
		if (docenti.size() == 0) {
			System.out.println("Nessun docente assunto.");
		}

		for (Docente d : docenti) {
			System.out.println(d.getNome() + " " + d.getCognome() + ", nato nel " + d.getAnnoNascita() + ", materia "
					+ d.getMateria());
		}
	}

	public static void stampaSoci(ArrayList<SocioClub> soci) {
		if (soci.size() == 0) {
			System.out.println("Nessun socio iscritto.");
		}

		for (SocioClub socio : soci) {
			System.out.println(socio.getNome() + " " + socio.getCognome() + ", certificato "
					+ socio.getAnnoCertificato() + " (dott. " + socio.getMedico() + ")");
		}
	}
}