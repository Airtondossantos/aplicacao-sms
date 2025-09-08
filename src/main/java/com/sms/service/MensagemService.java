package com.sms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sms.model.Mensagens;
import com.sms.repositorio.RepositorioMensagens;

@Service
public class MensagemService {
    private final RepositorioMensagens repositorio;

    public MensagemService(RepositorioMensagens repositorio) {
        this.repositorio = repositorio;
    }

    public Mensagens salvar(Mensagens mensagem) {
        mensagem.setStatus("Pendente");
        mensagem.setDataCriaçao(java.time.LocalDateTime.now());
        return repositorio.save(mensagem);
    }

    public List<Mensagens> listarTodas() {
        return repositorio.findAll();
    }

    public List<Mensagens> listarPorStatus(String status) {
        return repositorio.findBystatus(status);
    }

    public Mensagens atualizarStatus(Mensagens mensagem) {
        mensagem.setStatus("Enviada");
        return repositorio.save(mensagem);
    }
    public Mensagens buscarPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada"));

    }   
}

    