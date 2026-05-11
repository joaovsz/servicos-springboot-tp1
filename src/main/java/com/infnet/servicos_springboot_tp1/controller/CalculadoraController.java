package com.infnet.servicos_springboot_tp1.controller;

import com.infnet.servicos_springboot_tp1.dto.OperacaoRequest;
import com.infnet.servicos_springboot_tp1.dto.OperacaoResponse;
import com.infnet.servicos_springboot_tp1.service.CalculadoraService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculadora")
@RequiredArgsConstructor
public class CalculadoraController {

	private final CalculadoraService calculadoraService;

	@RequestMapping(value = "/adicao", method = RequestMethod.GET)
	public ResponseEntity<OperacaoResponse> adicaoGet(
			@RequestParam Double numero1,
			@RequestParam Double numero2
	) {
		return responder("adicao", numero1, numero2, calculadoraService.somar(numero1, numero2));
	}

	@RequestMapping(value = "/adicao", method = RequestMethod.POST)
	public ResponseEntity<OperacaoResponse> adicaoPost(@RequestBody OperacaoRequest request) {
		return responder("adicao", request.getNumero1(), request.getNumero2(),
				calculadoraService.somar(request.getNumero1(), request.getNumero2()));
	}

	@RequestMapping(value = "/subtracao", method = RequestMethod.GET)
	public ResponseEntity<OperacaoResponse> subtracaoGet(
			@RequestParam Double numero1,
			@RequestParam Double numero2
	) {
		return responder("subtracao", numero1, numero2, calculadoraService.subtrair(numero1, numero2));
	}

	@RequestMapping(value = "/subtracao", method = RequestMethod.POST)
	public ResponseEntity<OperacaoResponse> subtracaoPost(@RequestBody OperacaoRequest request) {
		return responder("subtracao", request.getNumero1(), request.getNumero2(),
				calculadoraService.subtrair(request.getNumero1(), request.getNumero2()));
	}

	@RequestMapping(value = "/multiplicacao", method = RequestMethod.GET)
	public ResponseEntity<OperacaoResponse> multiplicacaoGet(
			@RequestParam Double numero1,
			@RequestParam Double numero2
	) {
		return responder("multiplicacao", numero1, numero2, calculadoraService.multiplicar(numero1, numero2));
	}

	@RequestMapping(value = "/multiplicacao", method = RequestMethod.POST)
	public ResponseEntity<OperacaoResponse> multiplicacaoPost(@RequestBody OperacaoRequest request) {
		return responder("multiplicacao", request.getNumero1(), request.getNumero2(),
				calculadoraService.multiplicar(request.getNumero1(), request.getNumero2()));
	}

	@RequestMapping(value = "/divisao", method = RequestMethod.GET)
	public ResponseEntity<OperacaoResponse> divisaoGet(
			@RequestParam Double numero1,
			@RequestParam Double numero2
	) {
		return responder("divisao", numero1, numero2, calculadoraService.dividir(numero1, numero2));
	}

	@RequestMapping(value = "/divisao", method = RequestMethod.POST)
	public ResponseEntity<OperacaoResponse> divisaoPost(@RequestBody OperacaoRequest request) {
		return responder("divisao", request.getNumero1(), request.getNumero2(),
				calculadoraService.dividir(request.getNumero1(), request.getNumero2()));
	}

	@RequestMapping(value = "/exponenciacao", method = RequestMethod.GET)
	public ResponseEntity<OperacaoResponse> exponenciacaoGet(
			@RequestParam Double numero1,
			@RequestParam Double numero2
	) {
		return responder("exponenciacao", numero1, numero2, calculadoraService.exponenciar(numero1, numero2));
	}

	@RequestMapping(value = "/exponenciacao", method = RequestMethod.POST)
	public ResponseEntity<OperacaoResponse> exponenciacaoPost(@RequestBody OperacaoRequest request) {
		return responder("exponenciacao", request.getNumero1(), request.getNumero2(),
				calculadoraService.exponenciar(request.getNumero1(), request.getNumero2()));
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> tratarErroDeOperacao(IllegalArgumentException exception) {
		return ResponseEntity.badRequest().body(exception.getMessage());
	}

	private ResponseEntity<OperacaoResponse> responder(String operacao, Double numero1, Double numero2, Double resultado) {
		return ResponseEntity.ok(new OperacaoResponse(operacao, numero1, numero2, resultado));
	}
}
