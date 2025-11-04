package br.com.bpmachado.instituicao.financeira.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="Contrato")
@Data
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String clienteCpfCnpj;

    @Column(nullable = false)
    private BigDecimal valorTotal;

    @Column(nullable = false)
    private BigDecimal taxaMensal;

    @Column(nullable = false)
    private Integer prazoMeses;

    @Column(nullable = false)
    private LocalDate dataVencimentoPrimeiraParcela;

    @Enumerated(EnumType.STRING)
    private TipoVeiculo tipoVeiculo;

    @Enumerated(EnumType.STRING)
    private CondicaoVeiculo condicaoVeiculo;

    @OneToMany(mappedBy = "contrato", cascade = CascadeType.ALL)
    private List<Pagamento> pagamentos = new ArrayList<>();
}
