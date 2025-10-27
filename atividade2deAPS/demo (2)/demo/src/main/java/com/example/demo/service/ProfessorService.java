package com.example.demo.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Professor;
import com.example.demo.repository.ProfessorRepository;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public List<Professor> listar(){
        return professorRepository.findAll();
    }

    public Optional<Professor> buscarPorCodigo(Integer codigo) {
        return professorRepository.findById(codigo);
    }

    public Professor salvar(Professor professor){
        return professorRepository.save(professor);
    }

    public void deletar(Integer codigo){
        professorRepository.deleteById(codigo);
    }

    public Professor atualizar(Integer codigo, Professor novoProfessor){
        Professor professorExistente = this.buscarPorCodigo(codigo).orElseThrow(() -> new RuntimeException
        ("Professor não encontrado"));

        professorExistente.setNome(novoProfessor.getNome());
        professorExistente.setEspecialidade(novoProfessor.getEspecialidade());
        
        return professorRepository.save(novoProfessor);
    }
}
