package com.sms.model;


import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Mensagens {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String destinatario;
    private String conteudo;
    private LocalDateTime dataCriacao;
    private String status;

    public Mensagens() {}

    public Mensagens(String destinatario, String conteudo, LocalDateTime dataCriaçao) {
        this.destinatario = destinatario;
        this.conteudo = conteudo;
        this.dataCriacao = dataCriaçao;
        this.status = "Pendente";

    }

    public Long getId() {
        return id;
    }
    public String getDestinatario() {
        return destinatario;
    }
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
    public String getConteudo() {
        return conteudo;
    }
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
    public LocalDateTime getDataCriaçao() {
        return dataCriacao;
    }
    public void setDataCriaçao(LocalDateTime dataCriaçao) {
        this.dataCriacao = dataCriaçao;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}

    
    