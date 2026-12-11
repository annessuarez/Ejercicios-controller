package org.cuatrovientos.desweb.ejercicios_controller.C4_network;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/network")
public class ClassroomNetworkController {

	static final String SESSION_USER = "userName";
	static final String SESSION_LANGUAGE = "language";
	static final String CENTER_URL = "https://www.cuatrovientos.org";

	private final ClassroomNetworkService networkService;

	public ClassroomNetworkController(ClassroomNetworkService networkService) {
		this.networkService = networkService;
	}

	@GetMapping
	public String signinPage(HttpSession session) {
		if (session.getAttribute(SESSION_USER) != null) {
			return "redirect:/network/profile";
		}
		return "C4_network/signin";
	}

	@PostMapping("/signin")
	public String signin(
			@RequestParam(defaultValue = "") String name,
			HttpSession session,
			RedirectAttributes redirectAttributes) {
		if (!networkService.isValidName(name)) {
			redirectAttributes.addFlashAttribute("error", "El nombre solo puede contener letras.");
			return "redirect:/network";
		}
		session.setAttribute(SESSION_USER, name);
		redirectAttributes.addFlashAttribute("message", "Sesión iniciada correctamente.");
		return "redirect:/network/profile";
	}

	@PostMapping("/language")
	public String changeLanguage(
			@RequestParam(defaultValue = "") String language,
			HttpSession session,
			RedirectAttributes redirectAttributes) {
		if (!networkService.isValidLanguage(language)) {
			redirectAttributes.addFlashAttribute("error", "Idioma no válido. Elige es, en o fr.");
			return "redirect:/network/profile";
		}
		session.setAttribute(SESSION_LANGUAGE, language);
		redirectAttributes.addFlashAttribute("message", "Idioma actualizado.");
		return "redirect:/network/profile";
	}

	@GetMapping("/profile")
	public String profile(
			HttpSession session,
			Model model,
			RedirectAttributes redirectAttributes) {
		String userName = (String) session.getAttribute(SESSION_USER);
		if (userName == null) {
			redirectAttributes.addFlashAttribute("error", "Debes iniciar sesión primero.");
			return "redirect:/network";
		}
		String language = networkService.resolveLanguage((String) session.getAttribute(SESSION_LANGUAGE));
		model.addAttribute("userName", userName);
		model.addAttribute("language", language);
		model.addAttribute("languageLabel", networkService.languageLabel(language));
		model.addAttribute("greeting", networkService.buildGreeting(userName, language));
		return "C4_network/profile";
	}

	@GetMapping("/info")
	public String info() {
		return "redirect:" + CENTER_URL;
	}

	@PostMapping("/logout")
	public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
		session.invalidate();
		redirectAttributes.addFlashAttribute("message", "Sesión cerrada correctamente.");
		return "redirect:/network";
	}
}