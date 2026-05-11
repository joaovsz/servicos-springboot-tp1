package com.infnet.servicos_springboot_tp1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperacaoRequest {

	private Double numero1;
	private Double numero2;
}
