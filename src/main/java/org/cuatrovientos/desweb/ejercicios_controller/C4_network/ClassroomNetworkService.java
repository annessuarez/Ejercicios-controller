package org.cuatrovientos.desweb.ejercicios_controller.C4_network;

import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class ClassroomNetworkService {

	private static final String DEFAULT_LANGUAGE = "es";
	private static final Set<String> SUPPORTED_LANGUAGES = Set.of("es", "en", "fr");

	public boolean isValidName(String name) {
		return name != null && name.matches("[\\p{L}]+");
	}

	public boolean isValidLanguage(String language) {
		return language != null && SUPPORTED_LANGUAGES.contains(language);
	}

	public String resolveLanguage(String language) {
		return isValidLanguage(language) ? language : DEFAULT_LANGUAGE;
	}

	public String buildGreeting(String name, String language) {
		return switch (resolveLanguage(language)) {
			case "en" -> "Hello, " + name + "!";
			case "fr" -> "Bonjour, " + name + "!";
			default -> "Hola, " + name + "!";
		};
	}

	public String languageLabel(String language) {
		return switch (resolveLanguage(language)) {
			case "en" -> "English";
			case "fr" -> "Français";
			default -> "Español";
		};
	}
}