package org.example.oficina.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@Valid
public record VeiculoRequestDTO(

        //TODO: colocar validações de entrada de dados
        @NotBlank(message = "A placa é obrigatória")
        String placa,

        @NotBlank(message = "O modelo do carro é obrigatório")
        String modelo,

        @NotBlank(message = "O ano é obrigatório")
        Integer ano,

        Long idCliente
) {
}
