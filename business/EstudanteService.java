package business;

import DTO.EstudanteDTO;
import model.Disciplina;
import model.Estudante;

public class EstudanteService {

    public void matricular(
            Estudante estudante,
            Disciplina disciplina) {

        estudante.matricular(disciplina);
        disciplina.adicionarEstudante(estudante);
    }

    public void editarEstudante(
            Estudante estudante,
            String nome,
            int idade,
            String curso) {

        estudante.setNome(nome);
        estudante.setIdade(idade);
        estudante.setCurso(curso);
    }

    public EstudanteDTO toDTO(
            Estudante estudante) {

        String nomeDisciplina = "Nenhuma";

        if(estudante.getDisciplina() != null) {

            nomeDisciplina =
                    estudante
                    .getDisciplina()
                    .getNome();
        }

        return new EstudanteDTO(
                estudante.getNome(),
                estudante.getIdade(),
                estudante.getMatricula(),
                estudante.getCurso(),
                nomeDisciplina
        );
    }
}
