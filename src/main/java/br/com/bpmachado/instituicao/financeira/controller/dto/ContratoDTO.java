package br.com.bpmachado.instituicao.financeira.controller.dto;

import br.com.bpmachado.instituicao.financeira.model.CondicaoVeiculo;
import br.com.bpmachado.instituicao.financeira.model.TipoVeiculo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.br.CNPJ;
import org.hibernate.validator.constraints.br.CPF;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Schema(name = "Contrato")
public class ContratoDTO {
    public UUID id;

    @NotBlank(message = "Campo obrigatorio!")
    @Schema(description = "clienteCpfCnpj")
    public String clienteCpfCnpj;

    @NotNull(message = "Valor total é obrigatório")
    @Schema(description = "valorTotal")
    @Digits(integer = 13, fraction = 2, message = "Valor total deve ter até 13 dígitos inteiros e 2 decimais")
    @DecimalMin(value = "0.00", inclusive = false, message = "Valor total deve ser maior que zero")
    public BigDecimal valorTotal;

    @NotNull(message = "Taxa mensal é obrigatória")
    @Schema(description = "taxaMensal")
    @DecimalMin(value = "0.01", message = "Taxa mínima é 0.01")
    @DecimalMax(value = "100.00", message = "Taxa máxima é 100.00")
    public BigDecimal taxaMensal;

    @NotNull(message = "Prazo em meses é obrigatório")
    @Schema(description = "prazoMeses")
    @Min(value = 1, message = "Prazo mínimo é 1 mês")
    @Max(value = 360, message = "Prazo máximo é 360 meses")
    public Integer prazoMeses;

    @NotNull(message = "Data de vencimento é obrigatória")
    @Schema(description = "dataVencimentoPrimeiraParcela")
    @FutureOrPresent(message = "A data deve ser hoje ou no futuro")
    public LocalDate dataVencimentoPrimeiraParcela;

    @NotNull(message = "Tipo de veículo é obrigatório")
    @Schema(description = "tipoVeiculo")
    public TipoVeiculo tipoVeiculo;

    @NotNull(message = "Condição do veículo é obrigatória")
    @Schema(description = "condicaoVeiculo")
    public CondicaoVeiculo condicaoVeiculo;
}
