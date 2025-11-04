package br.com.bpmachado.instituicao.financeira.repository;

import br.com.bpmachado.instituicao.financeira.model.Contrato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, UUID> {
    Page<Contrato> findByClienteCpfCnpj(String cpfCnpj, Pageable pageable);
    List<Contrato> findByClienteCpfCnpj(String cpfCnpj);
}
