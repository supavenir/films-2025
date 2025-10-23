package sio.films.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Film {
	private Long id;
	private String titre = "";
	private String realisateur = "";
	private int annee;
	private Integer note = null;

	public void updateFrom(Film f) {
		this.titre = f.titre;
		this.realisateur = f.realisateur;
		this.annee = f.annee;
		this.note = f.note;
	}
}
