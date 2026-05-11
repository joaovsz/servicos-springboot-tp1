package com.infnet.servicos_springboot_tp1.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

	public Double somar(Double numero1, Double numero2) {
		return numero1 + numero2;
	}

	public Double subtrair(Double numero1, Double numero2) {
		return numero1 - numero2;
	}

	public Double multiplicar(Double numero1, Double numero2) {
		return numero1 * numero2;
	}

	public Double dividir(Double numero1, Double numero2) {
		if (numero2 == 0) {
			throw new IllegalArgumentException("Nao e possivel dividir por zero.");
		}

		return numero1 / numero2;
	}

	public Double exponenciar(Double numero1, Double numero2) {
		return Math.pow(numero1, numero2);
	}
}
