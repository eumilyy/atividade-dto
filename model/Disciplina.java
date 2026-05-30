package model;

import java.util.ArrayList;

public class Disciplina {

    private String nome;
    private String professor;
    private String codigo;
    private ArrayList<Estudante> estudantes;

    public Disciplina(
            String nome,
            String professor,
            String codigo) {

        this.nome = nome;
        this.professor = professor;
        this.codigo = codigo;
        estudantes = new ArrayList<>();
    }

    // GETS

    public String getNome() {
        return nome;
    }

    public String getProfessor() {
        return professor;
    }

    public String getCodigo() {
        return codigo;
    }

    public ArrayList<Estudante> getEstudantes() {
        return estudantes;
    }

    // SETS

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    // adicionar estudante

    public void adicionarEstudante(
            Estudante estudante) {

        estudantes.add(estudante);
    }
}
