package br.com.manytomany.controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import br.com.manytomany.models.Aluno;
import br.com.manytomany.models.Curso;
import br.com.manytomany.repository.AlunoRepository;
import br.com.manytomany.repository.CursoRepository;

@RestController
public class Controle {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    // Injeção via construtor (Melhor prática)
    public Controle(AlunoRepository alunoRepository, CursoRepository cursoRepository) {
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    @PostMapping("/alunos")
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @PostMapping("/cursos")
    public Curso criarCurso(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }

    @PostMapping("/alunos/{alunoId}/cursos/{cursoId}")
    public Aluno associarAlunoCurso(
        @PathVariable int alunoId, // Nome deve bater com o da rota {}
        @PathVariable int cursoId
    ) {
        // Buscando pelos IDs corretos passados na URL
        Aluno a = alunoRepository.findById(alunoId);
        Curso c = cursoRepository.findById(cursoId);

        // Adiciona e salva
        a.getCursos().add(c);
        return alunoRepository.save(a);
    }
}