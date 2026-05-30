package DTO;

public class EstudanteDTO {

    private String nome;
    private int idade;
    private String matricula;
    private String curso;
    private String disciplina;

    public EstudanteDTO(
            String nome,
            int idade,
            String matricula,
            String curso,
            String disciplina) {

        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.curso = curso;
        this.disciplina = disciplina;
    }

    @Override
    public String toString() {

        return "Nome: " + nome +
               " | Idade: " + idade +
               " | Matrícula: " + matricula +
               " | Curso: " + curso +
               " | Disciplina: " + disciplina;
    }
}
