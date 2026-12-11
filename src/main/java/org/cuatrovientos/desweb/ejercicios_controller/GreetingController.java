package org.cuatrovientos.desweb.ejercicios_controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class GreetingController {

	@GetMapping("/greet/{something}")
	public String greeting(@PathVariable String something, Model model) {
		model.addAttribute("something", something);
		return "greet";
	}
}
