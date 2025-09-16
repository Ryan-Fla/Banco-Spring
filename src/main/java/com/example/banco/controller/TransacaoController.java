package com.example.banco.controller;

import com.example.banco.model.Transacao;
import com.example.banco.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final TransacaoService  transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }
    @GetMapping
    public List<Transacao> listarTodas(){
        return transacaoService.listarTodas();
    }
    @GetMapping("/{id}")
    public Optional<Transacao> buscarPorId(@PathVariable Long id){
        return transacaoService.buscarPorId(id);
    }
    @PostMapping("/{contaId}")
    public Transacao registrar(@PathVariable Long contaId,
                               @RequestBody @Valid Transacao transacao) {
        return transacaoService.registrarTransacao(contaId, transacao);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        transacaoService.deletar(id);
    }

    @GetMapping("/conta/{contaId}")
    public List<Transacao> listarPorConta(@PathVariable Long contaId) {
        return transacaoService.listarPorConta(contaId);
    }
}
