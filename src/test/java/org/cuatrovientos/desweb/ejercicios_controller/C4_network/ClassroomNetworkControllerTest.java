package org.cuatrovientos.desweb.ejercicios_controller.C4_network;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(ClassroomNetworkController.class)
@Import(ClassroomNetworkService.class)
class ClassroomNetworkControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void signsInWithLettersOnlyAndRedirectsToProfile() throws Exception {
		mockMvc.perform(post("/network/signin").param("name", "Ane"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network/profile"))
				.andExpect(request().sessionAttribute("userName", "Ane"))
				.andExpect(flash().attributeExists("message"));
	}

	@Test
	void rejectsNameWithNumbersOrSymbols() throws Exception {
		mockMvc.perform(post("/network/signin").param("name", "Ane123"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network"))
				.andExpect(request().sessionAttributeDoesNotExist("userName"))
				.andExpect(flash().attributeExists("error"));
	}

	@Test
	void savesValidLanguageInSession() throws Exception {
		MockHttpSession session = new MockHttpSession();
		session.setAttribute("userName", "Ane");

		mockMvc.perform(post("/network/language").session(session).param("language", "fr"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network/profile"))
				.andExpect(request().sessionAttribute("language", "fr"));
	}

	@Test
	void rejectsUnsupportedLanguage() throws Exception {
		MockHttpSession session = new MockHttpSession();
		session.setAttribute("userName", "Ane");

		mockMvc.perform(post("/network/language").session(session).param("language", "de"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network/profile"))
				.andExpect(request().sessionAttributeDoesNotExist("language"))
				.andExpect(flash().attributeExists("error"));
	}

	@Test
	void rendersProfileInChosenLanguage() throws Exception {
		MockHttpSession session = new MockHttpSession();
		session.setAttribute("userName", "Ane");
		session.setAttribute("language", "en");

		mockMvc.perform(get("/network/profile").session(session))
				.andExpect(status().isOk())
				.andExpect(view().name("C4_network/profile"))
				.andExpect(model().attribute("greeting", "Hello, Ane!"))
				.andExpect(content().string(containsString("Hello, Ane!")));
	}

	@Test
	void redirectsToSigninWhenProfileAccessedWithoutSession() throws Exception {
		mockMvc.perform(get("/network/profile"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network"))
				.andExpect(flash().attributeExists("error"));
	}

	@Test
	void redirectsInfoToCenterWebsite() throws Exception {
		mockMvc.perform(get("/network/info"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("https://www.cuatrovientos.org"));
	}

	@Test
	void invalidatesSessionOnLogout() throws Exception {
		MockHttpSession session = new MockHttpSession();
		session.setAttribute("userName", "Ane");

		mockMvc.perform(post("/network/logout").session(session))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/network"))
				.andExpect(flash().attributeExists("message"));

		assertTrue(session.isInvalid());
	}
}