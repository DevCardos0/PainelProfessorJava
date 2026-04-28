import java.util.Scanner; // Importa a classe Scanner para ler dados do teclado

public class PainelProfessor {

    public static void main(String[] args) {

        // Cria o Scanner para entrada de dados
        Scanner scanner = new Scanner(System.in);

        // Arrays para armazenar os dados dos alunos (máximo 100)
        String[] nomes = new String[100];
        int[] idades = new int[100];
        double[] notas = new double[100];

        // Controla quantos alunos foram cadastrados
        int quantidadeAlunos = 0;

        // Variável para armazenar a opção do menu
        int opcao;

        // Loop principal do sistema (roda até escolher sair)
        do {
            // Exibe o menu
            System.out.println("\n--- PAINEL DO PROFESSOR ---");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");

            // Lê a opção escolhida
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o ENTER do teclado

            // -------------------------------
            // OPÇÃO 1: CADASTRAR ALUNO
            // -------------------------------
            if (opcao == 1) {

                // Verifica se ainda há espaço no array
                if (quantidadeAlunos < 100) {

                    // Lê o nome do aluno
                    System.out.print("Nome do aluno: ");
                    nomes[quantidadeAlunos] = scanner.nextLine();

                    // Lê a idade
                    System.out.print("Idade: ");
                    idades[quantidadeAlunos] = scanner.nextInt();

                    // Lê a nota
                    System.out.print("Nota: ");
                    notas[quantidadeAlunos] = scanner.nextDouble();

                    // Incrementa a quantidade de alunos cadastrados
                    quantidadeAlunos++;

                    // Mensagem de sucesso
                    System.out.println("Aluno cadastrado com sucesso!");

                } else {
                    // Caso o limite seja atingido
                    System.out.println("Limite de alunos atingido!");
                }

                // -------------------------------
                // OPÇÃO 2: LISTAR ALUNOS
                // -------------------------------
            } else if (opcao == 2) {

                // Verifica se há alunos cadastrados
                if (quantidadeAlunos == 0) {
                    System.out.println("Nenhum aluno cadastrado.");
                } else {

                    System.out.println("\n--- LISTA DE ALUNOS ---");

                    // Percorre todos os alunos cadastrados
                    for (int i = 0; i < quantidadeAlunos; i++) {

                        String situacao;

                        // Verifica a situação do aluno com base na nota
                        if (notas[i] >= 8) {
                            situacao = "Aprovado";
                        } else if (notas[i] >= 5) {
                            situacao = "Recuperação";
                        } else {
                            situacao = "Reprovado";
                        }

                        // Exibe os dados do aluno
                        System.out.println("Aluno " + (i + 1));
                        System.out.println("Nome: " + nomes[i]);
                        System.out.println("Idade: " + idades[i]);
                        System.out.println("Nota: " + notas[i]);
                        System.out.println("Situação: " + situacao);
                        System.out.println("-----------------------");
                    }
                }

                // -------------------------------
                // OPÇÃO 3: SAIR
                // -------------------------------
            } else if (opcao == 3) {
                System.out.println("Encerrando o sistema...");

                // -------------------------------
                // OPÇÃO INVÁLIDA
                // -------------------------------
            } else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 3); // Continua até o usuário escolher sair

        // Fecha o Scanner (boa prática)
        scanner.close();
    }
}