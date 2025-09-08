package com.sms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.model.Mensagens;
import com.sms.service.MensagemService;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private final MensagemService service;

    public MensagemController(MensagemService service) {
        this.service = service;
    }

    @GetMapping
    public List<Mensagens> listarMensagens() {
        return service.listarTodas();
    }

    @PostMapping
    public Mensagens criarMensagem(@RequestBody Mensagens mensagem) {
        return service.salvar(mensagem);
    }


    @PostMapping("/{id}/enviar")
    public Mensagens atualizarStatus(@PathVariable Long id){
        Mensagens mensagem = service.buscarPorId(id);
        return service.atualizarStatus(mensagem);
    }
}
    



