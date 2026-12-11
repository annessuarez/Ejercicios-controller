package org.cuatrovientos.desweb.ejercicios_controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(GreetingController.class)
class GreetingControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void greetsVariableInItalicsUsingTemplate() throws Exception {
		mockMvc.perform(get("/greet/mundo"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith("text/html"))
				.andExpect(view().name("greet"))
				.andExpect(model().attribute("something", "mundo"))
				.andExpect(content().string(containsString("<em>mundo</em>")));
	}

	@Test
	void escapesHtmlCharactersInTemplate() throws Exception {
		mockMvc.perform(get("/greet/{something}", "<script>alert(1)"))
				.andExpect(status().isOk())
				.andExpect(view().name("greet"))
				.andExpect(model().attribute("something", "<script>alert(1)"))
				.andExpect(content().string(containsString("<em>&lt;script&gt;alert(1)</em>")))
				.andExpect(content().string(not(containsString("<script>"))));
	}

	@Test
	void returnsNotFoundForDifferentRoute() throws Exception {
		mockMvc.perform(get("/otra-ruta"))
				.andExpect(status().isNotFound());
	}

	@Test
	void returnsNotFoundWhenPathVariableIsMissing() throws Exception {
		mockMvc.perform(get("/greet"))
				.andExpect(status().isNotFound());
	}
}
