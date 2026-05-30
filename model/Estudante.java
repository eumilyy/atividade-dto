package model;

public class Estudante {

    private String nome;
    private int idade;
    private String matricula;
    private String curso;
    private Disciplina disciplina;

    public Estudante(
            String nome,
            int idade,
            String matricula,
            String curso) {

        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.curso = curso;
    }

    public void matricular(
            Disciplina disciplina) {

        this.disciplina = disciplina;
    }

    // GETS

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    // SETS

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
