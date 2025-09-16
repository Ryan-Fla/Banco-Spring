package com.example.banco.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacao")
public class Transacao {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public BigDecimal valor;
    public LocalDateTime data;
    public String tipo;

    @ManyToOne
    @JoinColumn(name = "conta_id")
    public Conta conta;

    public Transacao() {
    }

    public Transacao(Long id, BigDecimal valor, LocalDateTime data, String tipo, Conta conta) {
        this.id = id;
        this.valor = valor;
        this.data = data;
        this.tipo = tipo;
        this.conta = conta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }
}
