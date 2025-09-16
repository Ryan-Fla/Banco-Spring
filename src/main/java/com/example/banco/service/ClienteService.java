package com.example.banco.service;

import com.example.banco.model.Cliente;
import com.example.banco.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    public List<Cliente> listarTodos(){
        return clienteRepository.findAll();
    }
    public Optional<Cliente> buscarPorid(Long id){
        return clienteRepository.findById(id);
    }
    public Cliente criar(Cliente cliente){
        return clienteRepository.save(cliente);
    }
    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        return clienteRepository.findById(id).map(cliente1 -> {
                    cliente1.setNome(clienteAtualizado.getNome());
                    cliente1.setEmail(clienteAtualizado.getEmail());
                    cliente1.setCpf(clienteAtualizado.getCpf());
                     return clienteRepository.save(cliente1);
                })
                .orElseThrow(() -> new RuntimeException("cliente não encontrado com ID: " + id));
    }
    public void deletar (Long id){
        clienteRepository.deleteById(id);
    }
}
