package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Estudante;

public interface EstudanteRepository extends JpaRepository <Estudante, Integer>{

}
