
package scuola;
 
public class Docente extends Persona {
 
	private String materia;
 
	public Docente(int annoNascita) {
		super(annoNascita);
	}
 
	// docenti tra i 30 e i 60 anni
	public boolean annoNascitaValido(int annoNascita) {
		return annoNascita >= ANNO_CORRENTE - 60 && annoNascita <= ANNO_CORRENTE - 30;
	}
 
	public String getMateria() {
		return materia;
	}
 
	// solo le materie di una scuola primaria
	public void setMateria(String materia) {
		switch (materia) {
		case "Italiano", "Matematica", "Inglese", "Storia", "Geografia", "Scienze", "Musica", "Arte",
				"Educazione fisica", "Tecnologia", "Religione":
			this.materia = materia;
			break;
		default:
			System.out.println("Errore: materia non insegnata nella scuola primaria.");
		}
	}
}
 