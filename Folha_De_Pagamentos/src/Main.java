import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome1 = sc.nextLine();

                    System.out.print("Matrícula: ");
                    int mat1 = sc.nextInt();

                    funcionarios.add(new Funcionario(mat1, nome1));

                    System.out.println("Funcionário cadastrado!");
                    break;

                case 2:

                    System.out.print("Nome: ");
                    String nome2 = sc.nextLine();

                    System.out.print("Matrícula: ");
                    int mat2 = sc.nextInt();

                    System.out.print("Valor das vendas: ");
                    double vendas = sc.nextDouble();

                    System.out.print("Percentual da comissão: ");
                    double percentual = sc.nextDouble();

                    funcionarios.add(
                            new FuncionarioComissionado(
                                    mat2,
                                    nome2,
                                    vendas,
                                    percentual
                            )
                    );

                    System.out.println("Funcionário cadastrado!");
                    break;

                case 3:

                    System.out.print("Nome: ");
                    String nome3 = sc.nextLine();

                    System.out.print("Matrícula: ");
                    int mat3 = sc.nextInt();

                    System.out.print("Quantidade de peças: ");
                    int quantidade = sc.nextInt();

                    System.out.print("Valor por peça: ");
                    double valorPeca = sc.nextDouble();

                    funcionarios.add(
                            new FuncionarioProducao(
                                    mat3,
                                    nome3,
                                    quantidade,
                                    valorPeca
                            )
                    );

                    System.out.println("Funcionário cadastrado!");
                    break;

                case 4:

                    System.out.println("\n===== FOLHA DE PAGAMENTO =====");

                    System.out.println("Total de funcionários: "
                            + funcionarios.size());

                    for (Funcionario f : funcionarios) {
                        f.exibirDados();
                    }

                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (opcao != 0);

        sc.close();
    }
}