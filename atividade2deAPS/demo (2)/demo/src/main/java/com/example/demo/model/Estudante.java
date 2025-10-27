package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class Estudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    private String nome;
    private Integer matricula;
    
    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "Estudante_Turma",
        joinColumns = @JoinColumn(name = "estudante_codigo"),
        inverseJoinColumns = @JoinColumn(name="turma_codigo")
        
    )
    private List<Turma> turmas;

}
