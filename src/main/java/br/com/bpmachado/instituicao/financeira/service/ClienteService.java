package br.com.bpmachado.instituicao.financeira.service;

import br.com.bpmachado.instituicao.financeira.controller.dto.ResumoClienteDTO;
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
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteService {
    private final PagamentoRepository pagamentoRepository;
    private final ContratoRepository contratoRepository;

    @Transactional
    public ResumoClienteDTO obterResumoCliente(String cpfCnpj) {

        log.info("Serviço para Obter resumo do cliente: {}", cpfCnpj);

        int contratosAtivos = 0;
        int totalParcelas = 0;
        int parcelasPagas = 0;
        int parcelasAtrasadas = 0;
        int parcelasAVencer = 0;
        int parcelasEmDia = 0;
        BigDecimal saldoDevedor = BigDecimal.ZERO;


        List<Contrato> contratos = Optional.ofNullable(
                        contratoRepository.findByClienteCpfCnpj(cpfCnpj))
                .filter(list -> !list.isEmpty())
                .orElseThrow(() -> new OperacaoNaoPermitidaException("Nenhum contrato encontrado para o cliente: " + cpfCnpj));

        contratosAtivos = contratos.size();

        for (Contrato contrato : contratos) {
            int prazo = contrato.getPrazoMeses();
            totalParcelas += prazo;

            List<Pagamento> pagamentos = contrato.getPagamentos();

            parcelasPagas += pagamentos.size();

            for (Pagamento pagamento : pagamentos) {
                LocalDate vencimento = contrato.getDataVencimentoPrimeiraParcela()
                        .plusMonths(pagamentos.indexOf(pagamento));

                if (pagamento.getDataPagamento().isAfter(vencimento)) {
                    parcelasAtrasadas++;
                } else {
                    parcelasEmDia++;
                }
            }

            int parcelasRestantes = contrato.getPrazoMeses() - pagamentos.size();
            parcelasAVencer += parcelasRestantes;

            BigDecimal totalPago = pagamentos.stream()
                    .map(Pagamento::getValorPago)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            saldoDevedor = saldoDevedor.add(contrato.getValorTotal().subtract(totalPago));
        }

        double percentualPagasEmDia = getPercentualPagasEmDia(parcelasPagas, (double) parcelasEmDia);

        return new ResumoClienteDTO(
                cpfCnpj,
                contratosAtivos,
                totalParcelas,
                parcelasPagas,
                parcelasAtrasadas,
                parcelasAVencer,
                percentualPagasEmDia,
                saldoDevedor
        );
    }

    private static double getPercentualPagasEmDia(int parcelasPagas, double parcelasEmDia) {
        return parcelasPagas > 0
                ? parcelasEmDia / parcelasPagas * 100
                : 0;
    }
}