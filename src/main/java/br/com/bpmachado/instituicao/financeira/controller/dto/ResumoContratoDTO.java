package br.com.bpmachado.instituicao.financeira.controller.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ResumoContratoDTO(
        UUID contratoId,
        BigDecimal valorTotal,
        BigDecimal totalPago,
        BigDecimal saldoDevedor,
        List<PagamentoResponseDTO> pagamentos
) {}
