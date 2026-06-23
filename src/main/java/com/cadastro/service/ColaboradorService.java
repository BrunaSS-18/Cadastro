package com.cadastro.service;

import com.cadastro.dto.ColaboradorRequestDTO;
import com.cadastro.exception.CpfJaCadastradoException;
import com.cadastro.exception.EmailNotFoundException;
import com.cadastro.exception.FuncionarioNotFoundException;
import com.cadastro.exception.ValidacaoException;
import com.cadastro.model.Colaboradores;
import com.cadastro.model.Departamento;
import com.cadastro.model.Role;
import com.cadastro.repository.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ColaboradorService {

    @Autowired
    private  ColaboradorRepository colaboradorRepository;

    public List<Colaboradores> listarTodos() {
        return colaboradorRepository.findAll();
    }

    public Colaboradores criarColaborador(ColaboradorRequestDTO dto) {
        if (colaboradorRepository.existsByCpf(dto.cpf())) {
            throw new CpfJaCadastradoException(dto.cpf());
        }
        if (colaboradorRepository.existsByEmail(dto.email())) {
            throw new EmailNotFoundException(dto.email());
        }

        Departamento depto;
        Role cargo;

        try {
            depto = Departamento.valueOf(dto.department().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ValidacaoException("Departamento inválido. Valores válidos: " + Arrays.toString(Departamento.values()));
        }

        try {
            cargo = Role.valueOf(dto.role().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ValidacaoException("Cargo inválido. Valores válidos: " + Arrays.toString(Role.values()));
        }

        Colaboradores colaboradores = Colaboradores.builder()
                .name(dto.name())
                .cpf(dto.cpf())
                .email(dto.email())
                .phone(dto.phone())
                .birthDate(dto.birthDate())
                .department(depto)
                .role(cargo)
                .build();

        return colaboradorRepository.save(colaboradores);
    }

    public void deletar(Long id) {

        if (!colaboradorRepository.existsById(id)) {
            throw new FuncionarioNotFoundException(id);
        }
        colaboradorRepository.deleteById(id);
    }
}

