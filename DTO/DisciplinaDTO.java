package DTO;

public class DisciplinaDTO {

    private String nome;
    private String professor;
    private String codigo;

    public DisciplinaDTO(
            String nome,
            String professor,
            String codigo) {

        this.nome = nome;
        this.professor = professor;
        this.codigo = codigo;
    }

    @Override
    public String toString() {

        return "Disciplina: " + nome +
               " | Professor: " + professor +
               " | Código: " + codigo;
    }
}
