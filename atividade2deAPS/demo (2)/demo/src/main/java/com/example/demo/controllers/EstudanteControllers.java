package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Estudante;
import com.example.demo.service.EstudanteService;

@RestController
@RequestMapping("/estudantes")
public class EstudanteControllers {

    @Autowired
    private EstudanteService estudanteService;

    @GetMapping
    public ResponseEntity<List<Estudante>> listarEstudante(){
        return ResponseEntity.ok(estudanteService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarEstudantePorCodigo(@PathVariable Integer id){
        return estudanteService.buscarPorCodigo(id)
        .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Estudante> salvarEstudante(@RequestBody Estudante estudante){
        Estudante estudanteSalvo = estudanteService.salvar(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(estudanteSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizarEstudante(@PathVariable Integer id, @RequestBody  Estudante novoEstudante){
        if(!estudanteService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        novoEstudante.setCodigo(id);
        Estudante estudanteSalvar = estudanteService.atualizar(id, novoEstudante);
        return ResponseEntity.status(HttpStatus.OK).body(estudanteSalvar);
    }   

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEstudante(@PathVariable Integer id){
        if(!estudanteService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        estudanteService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
