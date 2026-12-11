package org.cuatrovientos.desweb.ejercicios_controller.C2_calculator;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/calculator")
public class CalculatorController {

	private final CalculatorService calculatorService;

	public CalculatorController(CalculatorService calculatorService) {
		this.calculatorService = calculatorService;
	}

	@GetMapping("/add")
	public String addQuery(
			@RequestParam(defaultValue = "0") int left,
			@RequestParam(defaultValue = "0") int right,
			Model model) {
		int result = calculatorService.add(left, right);
		populateResult(model, "Suma", "%d + %d".formatted(left, right), result);
		return "C2_calculator/result";
	}

	@GetMapping("/add/{left}/{right}")
	public String add(@PathVariable int left, @PathVariable int right, Model model) {
		int result = calculatorService.add(left, right);
		populateResult(model, "Suma", "%d + %d".formatted(left, right), result);
		return "C2_calculator/result";
	}

	@GetMapping("/sub/{left}/{right}")
	public String sub(@PathVariable int left, @PathVariable int right, Model model) {
		int result = calculatorService.sub(left, right);
		populateResult(model, "Resta", "%d - %d".formatted(left, right), result);
		return "C2_calculator/result";
	}

	@GetMapping("/mul/{left}/{right}")
	public String mul(@PathVariable int left, @PathVariable int right, Model model) {
		int result = calculatorService.mul(left, right);
		populateResult(model, "Multiplicación", "%d * %d".formatted(left, right), result);
		return "C2_calculator/result";
	}


	// División por cero: se captura la excepción del servicio y se responde mostrando el error en la vista Thymeleaf.
	@GetMapping("/div/{left}/{right}")
	public String div(
			@PathVariable int left,
			@PathVariable int right,
			Model model,
			HttpServletResponse response) {
		model.addAttribute("operation", "División");
		model.addAttribute("expression", "%d / %d".formatted(left, right));
		try {
			int result = calculatorService.div(left, right);
			model.addAttribute("result", result);
		} catch (IllegalArgumentException ex) {
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			model.addAttribute("error", ex.getMessage());
		}
		return "C2_calculator/result";
	}

	private void populateResult(Model model, String operation, String expression, int result) {
		model.addAttribute("operation", operation);
		model.addAttribute("expression", expression);
		model.addAttribute("result", result);
	}
}