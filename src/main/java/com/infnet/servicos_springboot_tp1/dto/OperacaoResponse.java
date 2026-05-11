package com.infnet.servicos_springboot_tp1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OperacaoResponse {

	private String operacao;
	private Double numero1;
	private Double numero2;
	private Double resultado;
}
