package br.com.bpmachado.instituicao.financeira.controller;

import br.com.bpmachado.instituicao.financeira.controller.dto.ContratoDTO;
import br.com.bpmachado.instituicao.financeira.controller.mappers.ContratoMapper;
import br.com.bpmachado.instituicao.financeira.model.Contrato;
import br.com.bpmachado.instituicao.financeira.service.ContratoService;
import br.com.bpmachado.instituicao.financeira.util.CpfCnpjValidator;
import br.com.bpmachado.instituicao.financeira.validation.Validador;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/contratos")
@RequiredArgsConstructor
@Tag(name = "Contratos")
@Slf4j
public class ContratoController implements GenericController{

    private final ContratoService contratoService;
    private final ContratoMapper contratorMapper;

    @PostMapping
    @Operation(summary = "Salvar", description = "Cadastrar novo autor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cadastro com sucesso."),
            @ApiResponse(responseCode = "422", description = "Erro de validação."),
            @ApiResponse(responseCode = "409", description = "Autor já cadastrado.")
    })
    public ResponseEntity<Void> criarContrato(@RequestBody @Valid ContratoDTO dto) {
        log.info("Cadastrando um novo contrato para o cliente com CPF ou CNPJ: {}", dto.clienteCpfCnpj);

        Validador.validarCpfCnpj(dto.clienteCpfCnpj);

        Contrato contrato = contratorMapper.toEntity(dto);
        contratoService.criarContrato(contrato);
        URI location = gerarHeaderLocation(contrato.getId());
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obter contrato por id", description = "Retorna os dados do contrato por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado.")
    })
    public ResponseEntity<ContratoDTO> obterContratosPorId(@PathVariable String id) throws ChangeSetPersister.NotFoundException {
        log.info("Obter um novo contrato por id: {}", id);

        var idContrato = UUID.fromString(id);

        return contratoService.obterContratosPorId(idContrato)
                .map(contrato -> {
                    ContratoDTO dto = contratorMapper.toDto(contrato);
                    return ResponseEntity.ok(dto);
                }).orElseThrow( () -> new ChangeSetPersister.NotFoundException());
    }

    @GetMapping
    @Operation(summary = "Obter contrato por cpf ou cpnj", description = "Retorna os dados do contrato por cpf ou cnpj")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado.")
    })
    public ResponseEntity<Page<ContratoDTO>> obterContratosPorCpfCnpj(@RequestParam(required = false) String cpfCnpj,
                                                                      @RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size){

        log.info("Obter um novo contrato por cpf ou cnpj: {}", cpfCnpj);

        Validador.validarCpfCnpj(cpfCnpj);

        Pageable pageable = PageRequest.of(page, size, Sort.by("dataVencimentoPrimeiraParcela").ascending());
        Page<Contrato> resultadoPaginacaoContrato = contratoService.buscarPorCpfCnpj(cpfCnpj, pageable);

        Page<ContratoDTO> resultado = resultadoPaginacaoContrato.map(contratorMapper::toDto);

        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar", description = "Deletar os dados do contrato")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Contrato encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Contrato não encontrado."),
            @ApiResponse(responseCode = "400", description = "Contrato possui pagamento cadastrado.")
    })
    public ResponseEntity<Object> deletarContrato(@PathVariable String id) {
        log.info("Deletando um contrato por id: {}", id);

        return contratoService.obterContratosPorId(UUID.fromString(id)).map(
                contrato -> {
                    contratoService.deletarContrato(contrato);
                    return ResponseEntity.noContent().build();
                }).orElseGet( () -> ResponseEntity.notFound().build());
    }
}
