package br.com.bpmachado.instituicao.financeira.service;

import br.com.bpmachado.instituicao.financeira.controller.dto.PagamentoResponseDTO;
import br.com.bpmachado.instituicao.financeira.controller.dto.ResumoContratoDTO;
import br.com.bpmachado.instituicao.financeira.exceptions.OperacaoNaoPermitidaException;
import br.com.bpmachado.instituicao.financeira.model.Contrato;
import br.com.bpmachado.instituicao.financeira.model.Pagamento;
import br.com.bpmachado.instituicao.financeira.model.StatusPagamento;
import br.com.bpmachado.instituicao.financeira.repository.ContratoRepository;
import br.com.bpmachado.instituicao.financeira.repository.PagamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PagamentoService {
    private final PagamentoRepository pagamentoRepository;
    private final ContratoRepository contratoRepository;

    public void salvarPagamentoContrato(Pagamento pagamento, Contrato contrato) {

        pagamento.setStatusPagamento(validarStatusPagamento(pagamento, contrato));

        pagamentoRepository.save(pagamento);
    }

    public ResumoContratoDTO obterPagamentoPorContrato(UUID idContrato) {
        Contrato contrato = contratoRepository.findById(idContrato)
                .orElseThrow(() -> new OperacaoNaoPermitidaException("Contrato não encontrado"));

        List<Pagamento> pagamentos = pagamentoRepository.findByContratoId(idContrato);

        BigDecimal totalPago = pagamentos.stream()
                .map(Pagamento::getValorPago)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal saldoDevedor = contrato.getValorTotal().subtract(totalPago);

        List<PagamentoResponseDTO> pagamentoDTOs = pagamentos.stream()
                .map(p -> new PagamentoResponseDTO(p.getDataPagamento(), p.getValorPago(), p.getStatusPagamento()))
                .toList();

        return new ResumoContratoDTO(
                contrato.getId(),
                contrato.getValorTotal(),
                totalPago,
                saldoDevedor,
                pagamentoDTOs
        );
    }

    private StatusPagamento validarStatusPagamento(Pagamento pagamento, Contrato contrato) {
        int diaPagamento = pagamento.getDataPagamento().getDayOfMonth();
        int diaVencimento = contrato.getDataVencimentoPrimeiraParcela().getDayOfMonth();

        if (diaPagamento < diaVencimento) {
            return StatusPagamento.ANTECIPADO;
        } else if (diaPagamento == diaVencimento) {
            return StatusPagamento.EM_DIA;
        } else {
            return StatusPagamento.ATRASADO;
        }
    }

}
