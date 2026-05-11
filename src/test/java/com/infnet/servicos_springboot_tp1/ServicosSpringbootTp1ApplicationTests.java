package com.infnet.servicos_springboot_tp1;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ServicosSpringbootTp1ApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void deveExecutarOperacoesPorGet() throws Exception {
		mockMvc.perform(get("/api/calculadora/adicao").param("numero1", "10").param("numero2", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(15.0));

		mockMvc.perform(get("/api/calculadora/subtracao").param("numero1", "10").param("numero2", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(5.0));

		mockMvc.perform(get("/api/calculadora/multiplicacao").param("numero1", "10").param("numero2", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(50.0));

		mockMvc.perform(get("/api/calculadora/divisao").param("numero1", "10").param("numero2", "5"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(2.0));

		mockMvc.perform(get("/api/calculadora/exponenciacao").param("numero1", "2").param("numero2", "3"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(8.0));
	}

	@Test
	void deveExecutarOperacoesPorPost() throws Exception {
		mockMvc.perform(post("/api/calculadora/adicao")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"numero1\":10,\"numero2\":5}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(15.0));

		mockMvc.perform(post("/api/calculadora/subtracao")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"numero1\":10,\"numero2\":5}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(5.0));

		mockMvc.perform(post("/api/calculadora/multiplicacao")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"numero1\":10,\"numero2\":5}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(50.0));

		mockMvc.perform(post("/api/calculadora/divisao")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"numero1\":10,\"numero2\":5}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(2.0));

		mockMvc.perform(post("/api/calculadora/exponenciacao")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"numero1\":2,\"numero2\":3}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.resultado").value(8.0));
	}

	@Test
	void deveRetornarBadRequestAoDividirPorZero() throws Exception {
		mockMvc.perform(get("/api/calculadora/divisao").param("numero1", "10").param("numero2", "0"))
				.andExpect(status().isBadRequest());
	}

}
