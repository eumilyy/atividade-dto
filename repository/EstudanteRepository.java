package repository;

import java.util.ArrayList;
import model.Estudante;

public class EstudanteRepository {

    private ArrayList<Estudante> estudantes;

    public EstudanteRepository() {

        estudantes = new ArrayList<>();
    }

    public void adicionar(
            Estudante estudante) {

        estudantes.add(estudante);
    }

    public ArrayList<Estudante> listar() {

        return estudantes;
    }
}
