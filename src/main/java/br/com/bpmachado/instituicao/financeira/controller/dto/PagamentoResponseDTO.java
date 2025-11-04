package br.com.bpmachado.instituicao.financeira.controller.dto;

import br.com.bpmachado.instituicao.financeira.model.StatusPagamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagamentoResponseDTO(
        LocalDate dataPagamento,
        BigDecimal valorPago,
        StatusPagamento status
) {}
