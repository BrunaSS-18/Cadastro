package com.cadastro.repository;

import com.cadastro.model.Colaboradores;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository <Colaboradores, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}
