package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Turma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    private String codigoTurma;
    private String horario;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="codigo_professor")
    private Professor responsavel;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="codigo_curso")
    private Curso curso;

    @JsonIgnore
    @ManyToMany(mappedBy = "turmas")
    private List<Estudante> estudantes;
}
