package br.com.bpmachado.instituicao.financeira.controller.dto;

import br.com.bpmachado.instituicao.financeira.model.StatusPagamento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Pagamento")
public class PagamentoDTO {
    public UUID id;

    @Schema(description = "dataPagamento")
    @FutureOrPresent(message = "A data deve ser hoje ou no futuro")
    @NotNull(message = "Data de pagamento é obrigatória")
    public LocalDate dataPagamento;


    @Schema(description = "valorPago")
    @NotNull(message = "Valor total é obrigatório")
    public BigDecimal valorPago;
}
