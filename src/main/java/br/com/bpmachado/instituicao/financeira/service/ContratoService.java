package br.com.bpmachado.instituicao.financeira.service;

import br.com.bpmachado.instituicao.financeira.controller.dto.ContratoDTO;
import br.com.bpmachado.instituicao.financeira.model.Contrato;
import br.com.bpmachado.instituicao.financeira.repository.ContratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ContratoService {

    private final ContratoRepository contratoRepository;

    public void criarContrato(Contrato contrato) {
        contratoRepository.save(contrato);
    }

    public Optional<Contrato> obterContratosPorId(UUID id) {
        return contratoRepository.findById(id);
    }

    public void deletarContrato(Contrato contrato) {
        contratoRepository.delete(contrato);
    }

    public Page<Contrato> buscarPorCpfCnpj(String cpfCnpj, Pageable pageable) {
        return contratoRepository.findByClienteCpfCnpj(cpfCnpj, pageable);
    }
}
