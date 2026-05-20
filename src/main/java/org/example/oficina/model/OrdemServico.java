package org.example.oficina.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OrdemServico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLocal;

    private Long idOrdemServico;

    private String descricaoProblema;

    private String status;

    private Double valorServico;

    //TODO: transformar em entidade e colocar relacionamento

    public OrdemServico(){}

    public Long getIdLocal() {
        return idLocal;
    }

    public Long getIdOrdemServico() {
        return idOrdemServico;
    }

    public String descricaoProblema() {
        return descricaoProblema;
    }

    public String getStatus() {
        return status;
    }

    public Double getValorServico() {
        return valorServico;
    }

    public void setIdLocal(Long idLocal) {
        this.idLocal = idLocal;
    }

    public void setIdOrdemServico(Long idOrdemServico) {
        this.idOrdemServico = idOrdemServico;
    }

    public void setDescricaoProblema(String descricaoProblema) {
        this.descricaoProblema = descricaoProblema;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setValorServico(Double valorServico) {
        this.valorServico = valorServico;
    }
}

