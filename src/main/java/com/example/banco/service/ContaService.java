package com.example.banco.service;

import com.example.banco.model.Cliente;
import com.example.banco.model.Conta;
import com.example.banco.repository.ClienteRepository;
import com.example.banco.repository.ContaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ContaService {


    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;

    public ContaService(ContaRepository contaRepository, ClienteRepository clienteRepository) {
        this.contaRepository = contaRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Conta> listarTodas() {
        return contaRepository.findAll();
    }

    public Optional<Conta> buscarPorId(Long id) {
        return contaRepository.findById(id);
    }

    public Conta criar(Long clienteId, Conta conta) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
        conta.setCliente(cliente);
        conta.setSaldo(BigDecimal.ZERO);
        return contaRepository.save(conta);
    }

    public Conta atualizar(Long id, Conta contaAtualizada) {
        return contaRepository.findById(id).map(conta1 -> {
                    conta1.setNumeroConta(conta1.getNumeroConta());
                    return contaRepository.save(conta1);
                })
                .orElseThrow(() -> new RuntimeException("conta não encontrada com ID: " + id));
    }
    public void deletar(Long id) {
        contaRepository.deleteById(id);
    }

    @Transactional
    public void depositar(String numeroConta, BigDecimal valor) {
        Conta conta = contaRepository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));
        conta.setSaldo(conta.getSaldo().add(valor));
    }
    @Transactional
    public void sacar(String numeroConta, BigDecimal valor) {
        Conta conta = contaRepository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));
        if(conta.getSaldo().compareTo(valor) < 0){
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        conta.setSaldo(conta.getSaldo().subtract(valor));
    }
}
