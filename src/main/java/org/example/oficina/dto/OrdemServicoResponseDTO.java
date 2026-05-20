package org.example.oficina.dto;

public record OrdemServicoResponseDTO(
        Long idLocal,

        Long idOrdemServico,

        String descricaoProblema,

        String status,

        Double valorServico
) {
}
