package sio.films.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import sio.films.models.Film;

@Service
public class FilmService {
	private List<Film> films;
	private long nextId;

	public FilmService() {
		films = new ArrayList<>(List.of(new Film(1l, "Inception", "Nolan", 2010, 5),
				new Film(2l, "Matrix", "Wachowski", 1999, 4), new Film(3l, "Pulp fiction", "Tarantino", 1994, 5)));
		nextId = films.size() + 1;
	}

	public List<Film> findAll() {
		return films;
	}

	public Film findById(Long id) {
		for (Film f : films) {
			if (f.getId() == id) {
				return f;
			}
		}
		return null;
	}

	public void save(Film film) {
		Film existingFilm = findById(film.getId());
		if (existingFilm == null) {
			film.setId(nextId);
			nextId++;
			films.add(film);
		} else {
			existingFilm.updateFrom(film);
		}
	}

	public void deleteById(long id) {
		Film toRemove = findById(id);
		if (toRemove != null) {
			films.remove(toRemove);
		}
	}
}
