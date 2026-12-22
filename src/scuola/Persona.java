package scuola;

public abstract class Persona {

	public static final int ANNO_CORRENTE = 2026;

	private String nome;
	private String cognome;
	private int annoNascita; // resta 0 se l'anno non e' valido

	// l'anno di nascita si imposta solo qui: dopo non si puo' piu' modificare
	public Persona(int annoNascita) {
		setAnnoNascita(annoNascita);
	}

	// ogni sottoclasse decide quali anni di nascita sono validi
	public abstract boolean annoNascitaValido(int annoNascita);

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

	public int getAnnoNascita() {
		return annoNascita;
	}

	// private: dall'esterno l'anno di nascita non si puo' modificare
	private void setAnnoNascita(int annoNascita) {
		if (annoNascitaValido(annoNascita)) {
			this.annoNascita = annoNascita;
		} else {
			System.out.println("Errore: anno di nascita " + annoNascita + " non valido.");
		}
	}
}