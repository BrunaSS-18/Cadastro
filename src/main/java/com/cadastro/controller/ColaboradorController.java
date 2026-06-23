package com.cadastro.controller;


import com.cadastro.model.Colaboradores;
import com.cadastro.dto.ColaboradorRequestDTO;
import com.cadastro.service.ColaboradorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping ("/api/users")
@RestController
public class ColaboradorController {

    @Autowired
    private ColaboradorService colaboradorService;

    @GetMapping
    public ResponseEntity <List<Colaboradores>> listarTodos(){

        return ResponseEntity.ok(colaboradorService.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Colaboradores> criarColaborador(@Valid @RequestBody ColaboradorRequestDTO dto){
        Colaboradores salvo = colaboradorService.criarColaborador(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deletar(@PathVariable Long id){
        colaboradorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}