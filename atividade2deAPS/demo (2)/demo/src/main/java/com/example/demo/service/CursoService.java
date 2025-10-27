package com.example.demo.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Curso;
import com.example.demo.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> listar(){
        return cursoRepository.findAll();
    }

    public Optional<Curso> buscarPorCodigo(Integer codigo) {
        return cursoRepository.findById(codigo);
    }

    public Curso salvar(Curso curso){
        return cursoRepository.save(curso);
    }

    public void deletar(Integer codigo){
        cursoRepository.deleteById(codigo);
    }

    public Curso atualizar(Integer codigo, Curso novoCurso){
        Curso cursoExistente = this.buscarPorCodigo(codigo).orElseThrow(() -> new RuntimeException
        ("Curso não encontrado"));

        cursoExistente.setNome(novoCurso.getNome());
        cursoExistente.setCodigoCurso(novoCurso.getCodigoCurso());
        
        return cursoRepository.save(novoCurso);
    }
}
