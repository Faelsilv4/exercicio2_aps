package com.example.demo.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Estudante;
import com.example.demo.repository.EstudanteRepository;

@Service
public class EstudanteService {

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<Estudante> listar(){
        return estudanteRepository.findAll();
    }

    public Optional<Estudante> buscarPorCodigo(Integer codigo) {
        return estudanteRepository.findById(codigo);
    }

    public Estudante salvar(Estudante estudante){
        return estudanteRepository.save(estudante);
    }

    public void deletar(Integer codigo){
        estudanteRepository.deleteById(codigo);
    }

    public Estudante atualizar(Integer codigo, Estudante novoEstudante){
        Estudante estudanteExistente = this.buscarPorCodigo(codigo).orElseThrow(() -> new RuntimeException
        ("Estudante não encontrado"));

        estudanteExistente.setNome(novoEstudante.getNome());
        estudanteExistente.setMatricula(novoEstudante.getMatricula());
        
        return estudanteRepository.save(novoEstudante);
    }
}
