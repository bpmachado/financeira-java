package br.com.bpmachado.instituicao.financeira.controller.mappers;

import br.com.bpmachado.instituicao.financeira.controller.dto.PagamentoDTO;
import br.com.bpmachado.instituicao.financeira.model.Pagamento;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {

    public PagamentoDTO toDto(Pagamento entity) {
        if (entity == null) return null;

        PagamentoDTO dto = new PagamentoDTO();
        dto.id = entity.getId();
        dto.dataPagamento = entity.getDataPagamento();
        dto.valorPago = entity.getValorPago();
        return dto;
    }

    public Pagamento toEntity(PagamentoDTO dto) {
        if (dto == null) return null;

        Pagamento entity = new Pagamento();
        entity.setId(dto.id);
        entity.setDataPagamento(dto.dataPagamento);
        entity.setValorPago(dto.valorPago);
        return entity;
    }
}

