package scuola;

// i soci del club di pallavolo non sono persone della scuola: niente anno di nascita
public class SocioClub implements Certificato {

	private String nome;
	private String cognome;
	private int annoCertificato;
	private String medico;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome.length() >= 2) {
			this.nome = nome;
		} else {
			System.out.println("Errore: il nome deve avere almeno 2 caratteri.");
		}
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		if (cognome.length() >= 2) {
			this.cognome = cognome;
		} else {
			System.out.println("Errore: il cognome deve avere almeno 2 caratteri.");
		}
	}

	public int getAnnoCertificato() {
		return annoCertificato;
	}

	public void setAnnoCertificato(int annoCertificato) {
		if (annoCertificato >= Persona.ANNO_CORRENTE - 2 && annoCertificato <= Persona.ANNO_CORRENTE) {
			this.annoCertificato = annoCertificato;
		} else {
			System.out.println("Errore: il certificato deve essere del " + (Persona.ANNO_CORRENTE - 2) + " o successivo.");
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