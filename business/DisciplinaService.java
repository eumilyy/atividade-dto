package business;

import DTO.DisciplinaDTO;
import model.Disciplina;
import model.Estudante;

public class DisciplinaService {

    public void editarDisciplina(
            Disciplina disciplina,
            String nome,
            String professor) {

        disciplina.setNome(nome);
        disciplina.setProfessor(professor);
    }

    public DisciplinaDTO toDTO(
            Disciplina disciplina) {

        return new DisciplinaDTO(
                disciplina.getNome(),
                disciplina.getProfessor(),
                disciplina.getCodigo()
        );
    }

    public void listarEstudantes(
            Disciplina disciplina) {

        if(disciplina
                .getEstudantes()
                .isEmpty()) {

            System.out.println(
                    "Sem estudantes."
            );
        }

        else {

            for(Estudante e :
                    disciplina.getEstudantes()) {

                System.out.println(e.getNome());
            }
        }
    }
}
