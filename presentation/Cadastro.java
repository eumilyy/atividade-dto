package presentation;

import business.DisciplinaService;
import business.EstudanteService;
import java.util.Scanner;
import model.Disciplina;
import model.Estudante;
import repository.DisciplinaRepository;
import repository.EstudanteRepository;

public class Cadastro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EstudanteRepository estudanteRepo =
                new EstudanteRepository();

        DisciplinaRepository disciplinaRepo =
                new DisciplinaRepository();

        EstudanteService estudanteService =
                new EstudanteService();

        DisciplinaService disciplinaService =
                new DisciplinaService();

        int opcao;

        do {

            System.out.println("\nMENU");

            System.out.println(
                    "1 - Cadastrar Disciplina");

            System.out.println(
                    "2 - Cadastrar Estudante");

            System.out.println(
                    "3 - Inserir estudante na disciplina");

            System.out.println(
                    "4 - Listar tudo");

            System.out.println(
                    "5 - Editar disciplina");

            System.out.println(
                    "6 - Editar estudante");

            System.out.println(
                    "7 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {

                case 1:

                    System.out.print(
                            "Nome da disciplina: ");

                    String nomeD =
                            sc.nextLine();

                    System.out.print(
                            "Professor: ");

                    String prof =
                            sc.nextLine();

                    System.out.print(
                            "Código: ");

                    String cod =
                            sc.nextLine();

                    Disciplina disciplina =
                            new Disciplina(
                                    nomeD,
                                    prof,
                                    cod
                            );

                    disciplinaRepo
                            .adicionar(disciplina);

                    System.out.println(
                            "Disciplina cadastrada!");

                    break;

                case 2:

                    System.out.print("Nome: ");

                    String nome =
                            sc.nextLine();

                    System.out.print("Idade: ");

                    int idade =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Matrícula: ");

                    String mat =
                            sc.nextLine();

                    System.out.print(
                            "Curso: ");

                    String curso =
                            sc.nextLine();

                    Estudante estudante =
                            new Estudante(
                                    nome,
                                    idade,
                                    mat,
                                    curso
                            );

                    estudanteRepo
                            .adicionar(estudante);

                    System.out.println(
                            "Estudante cadastrado!");

                    break;

                case 3:

                    System.out.println(
                            "Escolha o estudante:");

                    for(int i = 0;
                        i < estudanteRepo.listar().size();
                        i++) {

                        System.out.println(
                                i + " - " +
                                estudanteRepo
                                        .listar()
                                        .get(i)
                                        .getNome()
                        );
                    }

                    int iAluno =
                            sc.nextInt();

                    System.out.println(
                            "Escolha a disciplina:");

                    for(int i = 0;
                        i < disciplinaRepo.listar().size();
                        i++) {

                        System.out.println(
                                i + " - " +
                                disciplinaRepo
                                        .listar()
                                        .get(i)
                                        .getNome()
                        );
                    }

                    int iDisciplina =
                            sc.nextInt();

                    Estudante est =
                            estudanteRepo
                                    .listar()
                                    .get(iAluno);

                    Disciplina disc =
                            disciplinaRepo
                                    .listar()
                                    .get(iDisciplina);

                    estudanteService
                            .matricular(est, disc);

                    System.out.println(
                            "Estudante matriculado!");

                    break;

                case 4:

                    System.out.println(
                            "\nDISCIPLINAS");

                    for(Disciplina d :
                            disciplinaRepo.listar()) {

                        System.out.println(
                                disciplinaService.toDTO(d)
                        );

                        disciplinaService
                                .listarEstudantes(d);
                    }

                    System.out.println(
                            "\nESTUDANTES");

                    for(Estudante e :
                            estudanteRepo.listar()) {

                        System.out.println(
                                estudanteService.toDTO(e)
                        );
                    }

                    break;

                case 5:

                    System.out.println(
                            "Escolha a disciplina:");

                    for(int i = 0;
                        i < disciplinaRepo.listar().size();
                        i++) {

                        System.out.println(
                                i + " - " +
                                disciplinaRepo
                                        .listar()
                                        .get(i)
                                        .getNome()
                        );
                    }

                    int iDisc =
                            sc.nextInt();

                    sc.nextLine();

                    Disciplina discEditar =
                            disciplinaRepo
                                    .listar()
                                    .get(iDisc);

                    System.out.print(
                            "Novo nome: ");

                    String novoNome =
                            sc.nextLine();

                    System.out.print(
                            "Novo professor: ");

                    String novoProfessor =
                            sc.nextLine();

                    disciplinaService
                            .editarDisciplina(
                                    discEditar,
                                    novoNome,
                                    novoProfessor
                            );

                    System.out.println(
                            "Disciplina editada!");

                    break;

                case 6:

                    System.out.println(
                            "Escolha o estudante:");

                    for(int i = 0;
                        i < estudanteRepo.listar().size();
                        i++) {

                        System.out.println(
                                i + " - " +
                                estudanteRepo
                                        .listar()
                                        .get(i)
                                        .getNome()
                        );
                    }

                    int iEst =
                            sc.nextInt();

                    sc.nextLine();

                    Estudante estEditar =
                            estudanteRepo
                                    .listar()
                                    .get(iEst);

                    System.out.print(
                            "Novo nome: ");

                    String novoNomeEst =
                            sc.nextLine();

                    System.out.print(
                            "Nova idade: ");

                    int novaIdade =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Novo curso: ");

                    String novoCurso =
                            sc.nextLine();

                    estudanteService
                            .editarEstudante(
                                    estEditar,
                                    novoNomeEst,
                                    novaIdade,
                                    novoCurso
                            );

                    System.out.println(
                            "Estudante editado!");

                    break;

                case 7:

                    System.out.println(
                            "Saindo...");

                    break;

                default:

                    System.out.println(
                            "Opção inválida!");
            }

        } while(opcao != 7);

        sc.close();
    }
}
