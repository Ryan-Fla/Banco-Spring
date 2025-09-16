package com.example.banco.service;

import com.example.banco.model.Conta;
import com.example.banco.model.Transacao;
import com.example.banco.repository.ContaRepository;
import com.example.banco.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransacaoService   {

    private final TransacaoRepository transacaoRepository;
    private final ContaRepository contaRepository;

    public TransacaoService(TransacaoRepository transacaoRepository, ContaRepository contaRepository) {
        this.transacaoRepository = transacaoRepository;
        this.contaRepository = contaRepository;
    }

    public List<Transacao> listarTodas(){
        return transacaoRepository.findAll();
    }
    public Optional<Transacao> buscarPorId(Long id){
        return transacaoRepository.findById(id);
    }
    public Transacao registrarTransacao(Long contaId, Transacao transacao){
        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));

         if ("SAQUE".equalsIgnoreCase(transacao.getTipo())) {
            if (conta.getSaldo().compareTo(transacao.getValor()) < 0) {
                throw new IllegalArgumentException("Saldo insuficiente");
            }
            conta.setSaldo(conta.getSaldo().subtract(transacao.getValor()));
        } else if ("DEPOSITO".equalsIgnoreCase(transacao.getTipo())) {
            conta.setSaldo(conta.getSaldo().add(transacao.getValor()));
        }

        transacao.setConta(conta);
        transacao.setData(LocalDateTime.now());
        return transacaoRepository.save(transacao);
    }
    public void deletar(Long id){
        transacaoRepository.deleteById(id);
    }
    public List<Transacao> listarPorConta(Long contaId){
        return transacaoRepository.findByContaId(contaId);
    }
}


