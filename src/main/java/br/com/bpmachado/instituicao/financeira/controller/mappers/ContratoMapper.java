package br.com.bpmachado.instituicao.financeira.controller.mappers;

import br.com.bpmachado.instituicao.financeira.controller.dto.ContratoDTO;
import br.com.bpmachado.instituicao.financeira.model.Contrato;
import org.springframework.stereotype.Component;

@Component
public class ContratoMapper {

    public Contrato toEntity(ContratoDTO dto) {
        if (dto == null) return null;

        Contrato contrato = new Contrato();
        contrato.setId(dto.id);
        contrato.setClienteCpfCnpj(dto.clienteCpfCnpj);
        contrato.setValorTotal(dto.valorTotal);
        contrato.setTaxaMensal(dto.taxaMensal);
        contrato.setPrazoMeses(dto.prazoMeses);
        contrato.setDataVencimentoPrimeiraParcela(dto.dataVencimentoPrimeiraParcela);
        contrato.setTipoVeiculo(dto.tipoVeiculo);
        contrato.setCondicaoVeiculo(dto.condicaoVeiculo);
        return contrato;
    }

    public ContratoDTO toDto(Contrato contrato) {
        if (contrato == null) return null;

        ContratoDTO dto = new ContratoDTO();
        dto.id = contrato.getId();
        dto.clienteCpfCnpj = contrato.getClienteCpfCnpj();
        dto.valorTotal = contrato.getValorTotal();
        dto.taxaMensal = contrato.getTaxaMensal();
        dto.prazoMeses = contrato.getPrazoMeses();
        dto.dataVencimentoPrimeiraParcela = contrato.getDataVencimentoPrimeiraParcela();
        dto.tipoVeiculo = contrato.getTipoVeiculo();
        dto.condicaoVeiculo = contrato.getCondicaoVeiculo();
        return dto;
    }
}
