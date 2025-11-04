package br.com.bpmachado.instituicao.financeira.controller.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ResumoClienteDTO(
        String clienteCpfCnpj,
        int contratosAtivos,
        int totalParcelas,
        int parcelasPagas,
        int parcelasAtrasadas,
        int parcelasAVencer,
        double percentualPagasEmDia,
        BigDecimal saldoDevedor
) {}
