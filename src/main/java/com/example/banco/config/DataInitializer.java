package com.example.banco.config;


import com.example.banco.model.Cliente;
import com.example.banco.model.Conta;
import com.example.banco.model.Transacao;
import com.example.banco.repository.ClienteRepository;
import com.example.banco.repository.ContaRepository;
import com.example.banco.repository.TransacaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(ClienteRepository clienteRepo,
                               ContaRepository contaRepo,
                               TransacaoRepository transacaoRepo) {
        return args -> {

            // --- Criando Clientes ---
            Cliente cliente1 = new Cliente();
            cliente1.setNome("João Silva");
            cliente1.setEmail("joao@email.com");
            cliente1.setCpf("111.111.111-11");
            clienteRepo.save(cliente1);

            Cliente cliente2 = new Cliente();
            cliente2.setNome("Maria Oliveira");
            cliente2.setEmail("maria@email.com");
            cliente2.setCpf("222.222.222-22");
            clienteRepo.save(cliente2);

            // --- Criando Contas ---
            Conta conta1 = new Conta();
            conta1.setNumeroConta("0001");
            conta1.setSaldo(new BigDecimal("1000.00"));
            conta1.setCliente(cliente1);
            contaRepo.save(conta1);

            Conta conta2 = new Conta();
            conta2.setNumeroConta("0002");
            conta2.setSaldo(new BigDecimal("500.00"));
            conta2.setCliente(cliente2);
            contaRepo.save(conta2);

            // --- Criando Transações ---
            Transacao t1 = new Transacao();
            t1.setConta(conta1);
            t1.setTipo("DEPOSITO");
            t1.setValor(new BigDecimal("200.00"));
            t1.setData(LocalDateTime.now());
            transacaoRepo.save(t1);

            Transacao t2 = new Transacao();
            t2.setConta(conta2);
            t2.setTipo("SAQUE");
            t2.setValor(new BigDecimal("50.00"));
            t2.setData(LocalDateTime.now());
            transacaoRepo.save(t2);

            System.out.println(">>> Dados iniciais inseridos com sucesso!");
        };
    }
}