package br.com.bpmachado.instituicao.financeira.repository;

import br.com.bpmachado.instituicao.financeira.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, UUID> {
    List<Pagamento> findByContratoId(UUID contratoId);
}
