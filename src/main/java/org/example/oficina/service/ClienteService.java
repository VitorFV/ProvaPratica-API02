package org.example.oficina.service;

import org.example.oficina.dto.ClienteRequestDTO;
import org.example.oficina.dto.ClienteResponseDTO;
import org.example.oficina.dto.VeiculoResponseDTO;
import org.example.oficina.exception.RecursoNaoEncontradoException;
import org.example.oficina.model.Cliente;
import org.example.oficina.model.Veiculo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public VeiculoResponseDTO buscarPorId(Long idCliente) {
        Veiculo veiculo = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado"));

        return converterParaResponse(cliente);
    }

    public ClienteResponseDTO cadastrar(ClienteRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.IdCliente())
    }

    public ClienteResponseDTO atualizar(Long idCliente, ClienteRequestDTO dto) {
    }

    public void deletar(Long idCliente) {
    }
}
