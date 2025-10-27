package com.example.demo.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Turma;
import com.example.demo.repository.TurmaRepository;

@Service
public class TurmaService {

    @Autowired
    private TurmaRepository turmaRepository;

    public List<Turma> listar(){
        return turmaRepository.findAll();
    }

    public Optional<Turma> buscarPorCodigo(Integer codigo) {
        return turmaRepository.findById(codigo);
    }

    public Turma salvar(Turma turma){
        return turmaRepository.save(turma);
    }

    public void deletar(Integer codigo){
        turmaRepository.deleteById(codigo);
    }

    public Turma atualizar(Integer codigo, Turma novoTurma){
        Turma turmaExistente = this.buscarPorCodigo(codigo).orElseThrow(() -> new RuntimeException
        ("Turma não encontrado"));

        turmaExistente.setCodigoTurma(novoTurma.getCodigoTurma());
        turmaExistente.setHorario(novoTurma.getHorario());
        
        return turmaRepository.save(novoTurma);
    }
}
