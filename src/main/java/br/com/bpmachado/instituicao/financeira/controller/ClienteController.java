package br.com.bpmachado.instituicao.financeira.controller;

import br.com.bpmachado.instituicao.financeira.controller.dto.ResumoClienteDTO;
import br.com.bpmachado.instituicao.financeira.controller.dto.ResumoContratoDTO;
import br.com.bpmachado.instituicao.financeira.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
@Tag(name = "Cliente")
@Slf4j
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping("/{cpfCnpj}/resumo")
    @Operation(summary = "Obter resumo do cliente", description = "Retorna os dados do resumo de cliente por Cpf ou CNPJ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "CPF ou CNPJ encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "CPF ou CNPJ encontrado não encontrado.")
    })
    public ResponseEntity<ResumoClienteDTO> ObterResumoCliente(@PathVariable String cpfCnpj) {
        log.info("Obter resumo do cliente: {}", cpfCnpj);

        ResumoClienteDTO resumoClienteDto = clienteService.obterResumoCliente(cpfCnpj);
        return ResponseEntity.ok(resumoClienteDto);
    }

}
