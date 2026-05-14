import static java.lang.IO.*;
public class sistema_turma {
    static void main(String[] args) {



        String[] nome = new String[10];
        double[] nota1 = new double[10];
        double[] nota2 = new double[10];
        double[] nota3 = new double[10];


        int totalCadastrado = 0;
        int opcao = 0;
        do {
            println("== Sistema de Turma ==");

            println(String.format("1 - Cadastrar aluno\n" +
                    "2 - Listar todos os alunos\n" +
                    "3 - Buscar aluno por nome / função inativa\n" +
                    "4 - Exibir média geral da turma / função inativa\n" + "0 - Sair"));
            print("Escolha uma opção: ");
             opcao = Integer.parseInt(readln());
            switch (opcao) {
                case 1: // cadastro aluno

                    if (totalCadastrado < 10) {


                        println("Informe o nome: ");
                        nome[totalCadastrado] = readln();

                            println("Digite nota 1: ");
                            nota1[totalCadastrado] = Double.parseDouble(readln());

                            println("Digite nota 2: ");
                            nota2[totalCadastrado] = Double.parseDouble(readln());

                            println("Digite nota 3: ");
                            nota3[totalCadastrado] = Double.parseDouble(readln());


                        println("Aluno cadastrado com sucesso!");

                    } else {
                        println("Turma cheia.");
                        break;
                    }
                    totalCadastrado++;
                    break;
                case 2: // Listar alunos
                    if (totalCadastrado >= 0) {
                        for (int i = 0; i < totalCadastrado; i++) {
                            println("Nome: " + nome[i] + " | Nota 1: " + nota1[i] + " | Nota 2: " + nota2[i] + " | Nota 3: " + nota3[i] + " | Média: " + (nota1[i] + nota2[i] + nota3[i])/3);

                        }
                    } else {
                        println("Nenhum aluno cadastrado");

                    }
                    break;

                case 3: // Buscar aluno
                    println("Informe o mome: ");

                    break;
                case 4: // Média geral da turma
                    println("");
                    break;
                default:
                    println("Obrigado por utilizar o sistema!");


            }



        }while(opcao != 0);
    }
}