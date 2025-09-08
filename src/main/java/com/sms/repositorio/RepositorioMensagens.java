package com.sms.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.model.Mensagens;

public interface RepositorioMensagens extends JpaRepository<Mensagens, Long> {
    List<Mensagens> findBystatus(String status);
}
