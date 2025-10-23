package sio.films.controllers;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller

public class TestController {

	private Map<Integer, String> chiffresRomains = Map.of(1, "I", 2, "II");

	@GetMapping("/test/{num}")
	public String testAction(@PathVariable int num, ModelMap model) {
		model.put("cr", chiffresRomains.get(num));
		return "/test/display";
	}

}
