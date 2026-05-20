package org.example.oficina.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Valid
public record OrdemServicoRequestDTO(

        @NotBlank(message = "A descrição do problema é obrigatório")
        String descricaoProblema,

        @NotBlank(message = "O status é obrigatório")
        String status,

        @NotBlank(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser positivo")
        Double valorServico
) {
}