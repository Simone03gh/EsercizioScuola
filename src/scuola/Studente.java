package scuola;

public class Studente extends Persona implements Certificato {

	// numero progressivo condiviso da tutti gli studenti, per la matricola
	private static int ultimoProgressivo = 0;

	private int classe;
	private String sezione;
	private String matricola;
	private int progressivo;
	private int annoCertificato;
	private String medico;

	public Studente(int annoNascita) {
		super(annoNascita);

		// il progressivo si assegna solo se l'anno di nascita e' stato accettato
		if (getAnnoNascita() != 0) {
			ultimoProgressivo++;
			progressivo = ultimoProgressivo;
		}
	}

	// scuola primaria: da 6 anni, fino a 12 per eventuali bocciature
	public boolean annoNascitaValido(int annoNascita) {
		return annoNascita >= ANNO_CORRENTE - 12 && annoNascita <= ANNO_CORRENTE - 6;
	}

	public int getClasse() {
		return classe;
	}

	public void setClasse(int classe) {
		if (classe >= 1 && classe <= 5) {
			this.classe = classe;
		} else {
			System.out.println("Errore: la classe va da 1 a 5.");
		}
	}

	public String getSezione() {
		return sezione;
	}

	// 4 sezioni: A, B, C, D; quando cambia la sezione si aggiorna la matricola
	public void setSezione(String sezione) {
		switch (sezione) {
		case "A", "B", "C", "D":
			this.sezione = sezione;
			setMatricola();
			break;
		default:
			System.out.println("Errore: la sezione deve essere A, B, C o D.");
		}
	}

	public String getMatricola() {
		return matricola;
	}

	// es. 18088B: anno 2018, progressivo 88, sezione B
	private void setMatricola() {
		StringBuilder sb = new StringBuilder();
		int anno = getAnnoNascita() % 100;

		if (anno < 10) {
			sb.append(0);
		}
		sb.append(anno);

		if (progressivo < 10) {
			sb.append("00");
		} else if (progressivo < 100) {
			sb.append(0);
		}
		sb.append(progressivo);

		sb.append(getSezione());
		matricola = sb.toString();
	}

	public int getAnnoCertificato() {
		return annoCertificato;
	}

	public void setAnnoCertificato(int annoCertificato) {
		if (annoCertificato >= ANNO_CORRENTE - 2 && annoCertificato <= ANNO_CORRENTE) {
			this.annoCertificato = annoCertificato;
		} else {
			System.out.println("Errore: il certificato deve essere del " + (ANNO_CORRENTE - 2) + " o successivo.");
		}
	}

	public String getMedico() {
		return medico;
	}

	public void setMedico(String medico) {
		if (medico.length() >= 2) {
			this.medico = medico;
		} else {
			System.out.println("Errore: il cognome del medico deve avere almeno 2 caratteri.");
		}
	}
}