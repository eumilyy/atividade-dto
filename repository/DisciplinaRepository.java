package repository;

import java.util.ArrayList;
import model.Disciplina;

public class DisciplinaRepository {

    private ArrayList<Disciplina> disciplinas;

    public DisciplinaRepository() {

        disciplinas = new ArrayList<>();
    }

    public void adicionar(
            Disciplina disciplina) {

        disciplinas.add(disciplina);
    }

    public ArrayList<Disciplina> listar() {

        return disciplinas;
    }
}
