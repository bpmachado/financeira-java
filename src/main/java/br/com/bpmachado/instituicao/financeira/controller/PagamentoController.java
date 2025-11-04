package br.com.bpmachado.instituicao.financeira.controller;

import br.com.bpmachado.instituicao.financeira.controller.dto.ContratoDTO;
import br.com.bpmachado.instituicao.financeira.controller.dto.PagamentoDTO;
import br.com.bpmachado.instituicao.financeira.controller.dto.ResumoContratoDTO;
import br.com.bpmachado.instituicao.financeira.controller.mappers.PagamentoMapper;
import br.com.bpmachado.instituicao.financeira.model.Contrato;
import br.com.bpmachado.instituicao.financeira.model.Pagamento;
import br.com.bpmachado.instituicao.financeira.service.ContratoService;
import br.com.bpmachado.instituicao.financeira.service.PagamentoService;
import br.com.bpmachado.instituicao.financeira.validation.Validador;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Controller
@Slf4j
@RequestMapping("/api/v1/contratos")
@RequiredArgsConstructor
@Tag(name = "Pagamentos")
public class PagamentoController implements GenericController {

    private final PagamentoService pagamentoService;
    private final PagamentoMapper pagamentoMapper;
    private final ContratoService contratoService;

    @PostMapping("/{id}/pagamentos")
    @Operation(summary = "Salvar", description = "Cadastrar novo pagamento para um contrato")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cadastro com sucesso."),
            @ApiResponse(responseCode = "422", description = "Erro de validação."),
            @ApiResponse(responseCode = "409", description = "Pagamento já cadastrado.")
    })
    public ResponseEntity<Void> criarPagamentoContrato(@PathVariable UUID id, @RequestBody @Valid PagamentoDTO pagamentoDTO) {
        log.info("Cadastrando um novo pagamento de contrato com {} valor de {} data de pagamento {}",
                pagamentoDTO.id, pagamentoDTO.valorPago, pagamentoDTO.dataPagamento);

        Contrato contrato = contratoService.obterContratosPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrato não encontrado"));

        Pagamento pagamento = pagamentoMapper.toEntity(pagamentoDTO);
        pagamento.setContrato(contrato);

        pagamentoService.salvarPagamentoContrato(pagamento, contrato);
        URI location = gerarHeaderLocation(pagamento.getId());
        return ResponseEntity.created(location).build();
    }


    @GetMapping("/{id}/pagamentos")
    @Operation(summary = "Obter pagamento efetuado por contrato", description = "Retorna os dados do pagamento efetuado e o saldo devedor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado.")
    })
    public ResponseEntity<ResumoContratoDTO> listarPagamentoPorContrato(@PathVariable String id) {
        log.info("Obter pagamento efetuado pelo contrato {}", id);

        var idContrato = UUID.fromString(id);
        ResumoContratoDTO resumoContratoDto = pagamentoService.obterPagamentoPorContrato(idContrato);
        return ResponseEntity.ok(resumoContratoDto);
    }

}
