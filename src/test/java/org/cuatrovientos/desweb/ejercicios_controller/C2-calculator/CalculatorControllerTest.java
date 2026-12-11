import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.cuatrovientos.desweb.ejercicios_controller.C2_calculator.CalculatorController;
import org.cuatrovientos.desweb.ejercicios_controller.C2_calculator.CalculatorService;

@WebMvcTest(CalculatorController.class)
@Import(CalculatorService.class)
class CalculatorControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void addsPathVariablesUsingTemplate() throws Exception {
		mockMvc.perform(get("/calculator/add/4/6"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 10))
				.andExpect(content().string(containsString("4 + 6")))
				.andExpect(content().string(containsString("10")));
	}

	@Test
	void addsQueryParamsWithDefaults() throws Exception {
		mockMvc.perform(get("/calculator/add"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 0));

		mockMvc.perform(get("/calculator/add").param("left", "7").param("right", "5"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 12));
	}

	@Test
	void subtractsPathVariables() throws Exception {
		mockMvc.perform(get("/calculator/sub/10/3"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 7));
	}

	@Test
	void multipliesPathVariables() throws Exception {
		mockMvc.perform(get("/calculator/mul/3/5"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 15));
	}

	@Test
	void dividesPathVariables() throws Exception {
		mockMvc.perform(get("/calculator/div/20/4"))
				.andExpect(status().isOk())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attribute("result", 5));
	}

	@Test
	void returnsBadRequestForNonNumericInput() throws Exception {
		mockMvc.perform(get("/calculator/add/abc/2"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void handlesDivisionByZeroWithoutStackTrace() throws Exception {
		mockMvc.perform(get("/calculator/div/10/0"))
				.andExpect(status().isBadRequest())
				.andExpect(view().name("calculator/result"))
				.andExpect(model().attributeExists("error"))
				.andExpect(content().string(containsString("No se puede dividir entre cero.")));
	}
}