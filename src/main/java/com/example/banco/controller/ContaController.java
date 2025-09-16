package com.example.banco.controller;

import com.example.banco.model.Cliente;
import com.example.banco.model.Conta;
import com.example.banco.service.ContaService;
import jakarta.validation.Valid;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @GetMapping
    public List<Conta> listar() {
        return contaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Optional<Conta> buscar(@PathVariable Long id) {
        return contaService.buscarPorId(id);
    }

    @PostMapping("/{clienteId}")
    public Conta criar(@PathVariable Long clienteId, @RequestBody @Valid Conta conta) {
        return contaService.criar(clienteId, conta);
    }

    @PutMapping("/{id}")
    public Conta atualizar(@PathVariable Long id, @RequestBody @Valid Conta conta) {
        return contaService.atualizar(id, conta);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        contaService.deletar(id);
    }

    @PostMapping("/deposito")
    public void depositar(@RequestParam String numeroConta,
                          @RequestParam BigDecimal valor) {
        contaService.depositar(numeroConta, valor);
    }

    @PostMapping("/saque")
    public void sacar(@RequestParam String numeroConta,
                      @RequestParam BigDecimal valor) {
        contaService.sacar(numeroConta, valor);
    }
}
