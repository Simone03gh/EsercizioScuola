package scuola;

// interfaccia per chi deve avere il certificato medico per la palestra
public interface Certificato {

	int getAnnoCertificato();

	// accetta solo certificati non piu' vecchi di due anni
	void setAnnoCertificato(int annoCertificato);

	String getMedico();

	void setMedico(String medico);
}