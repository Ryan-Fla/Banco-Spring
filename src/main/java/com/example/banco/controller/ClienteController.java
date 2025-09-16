package com.example.banco.controller;

import com.example.banco.model.Cliente;
import com.example.banco.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @GetMapping("/{id}")
    public List<Cliente> listarTodos(){
        return clienteService.listarTodos();
    }
    @GetMapping
    public Optional<Cliente> buscarPorid(@PathVariable Long id){
        return clienteService.buscarPorid(id);
    }
    @PostMapping
    public Cliente criar(@RequestBody @Valid Cliente cliente){
        return clienteService.criar(cliente);
    }
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Long id, @RequestBody @Valid Cliente cliente) {
        return clienteService.atualizar(id, cliente);
    }
    @DeleteMapping("/{id}")
    public void deletar (@PathVariable Long id){
        clienteService.deletar(id);
    }
}
