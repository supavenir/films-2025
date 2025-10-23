package sio.films.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import sio.films.models.Film;
import sio.films.services.FilmService;

@Controller
public class FilmController {

	@Autowired
	private FilmService filmService;

	@GetMapping()
	public String home() {
		return "index";
	}

	@GetMapping("/films")
	public String liste(Model model) {
		model.addAttribute("films", filmService.findAll());
		return "liste";
	}

	@GetMapping("/films/nouveau")
	public String formulaireAjout(Model model) {
		model.addAttribute("film", new Film());
		return "formulaire";
	}

	@PostMapping("/films")
	public RedirectView ajouterFilm(@ModelAttribute Film film, RedirectAttributes attr) {
		filmService.save(film);
		attr.addFlashAttribute("updatedFilm", film);
		return new RedirectView("/films");
	}

}
