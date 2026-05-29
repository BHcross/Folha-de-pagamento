
import java.util.ArrayList;
import java.util.Scanner;

public class Tela {

    private final Scanner entrada = new Scanner(System.in);
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();

    private void exibirMenu() {
        System.out.println("\n===== MENU DE CADASTRO =====\n");
        System.out.println("1 - Funcionário padrão");
        System.out.println("2 - Funcionário comissionado");
        System.out.println("3 - Funcionário de produção");
        System.out.println("4 - Gerar folha de pagamento");
        System.out.println("0 - Encerrar\n");
    }

    public void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerEntradaInt("Digite uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarFuncionarioPadrao();
                    break;
                case 2:
                    cadastrarFuncionarioComissionado();
                    break;
                case 3:
                    cadastrarFuncionarioProducao();
                    break;
                case 4:
                    exibirFolhaDePagamento();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Digite uma opção Válida.");
                    break;
            }
        } while (opcao != 0);

    }

    private void cadastrarFuncionarioPadrao() {
        String nome = lerNome();
        int matricula;
        do {
            matricula = lerEntradaInt("Matrícula: ");
        } while (matriculaExiste(matricula));
        FuncionarioPadrao funcionario = new FuncionarioPadrao(nome, matricula);

        funcionarios.add(funcionario);
        System.out.println("Funcionário padrão cadastrado com sucesso!");
    }

    private void cadastrarFuncionarioProducao() {
        String nome = lerNome();
        int matricula;
        double valorPorPeca;
        int quantidadeProduzida;
        do {
            matricula = lerEntradaInt("Matrícula: ");

        } while (matriculaExiste(matricula));

        quantidadeProduzida = lerEntradaInt("Informe quantidade de peças produzidas: ");
        valorPorPeca = lerEntradaDouble("Informe valor por peça: ");

        FuncionarioProducao funcionario = new FuncionarioProducao(nome, matricula, quantidadeProduzida, valorPorPeca);

        funcionarios.add(funcionario);
        System.out.println("Funcionário de produção cadastrado com sucesso!");
    }

    private void cadastrarFuncionarioComissionado() {
        String nome = lerNome();
        int matricula;
        double valorDasVendas;
        double percentual;
        do {
            matricula = lerEntradaInt("Matrícula: ");

        } while (matriculaExiste(matricula));

        valorDasVendas = lerEntradaDouble("Informe valor das vendas: ");
        percentual = lerEntradaDouble("Informe comissão percentual: ");

        FuncionarioComissionado funcionario = new FuncionarioComissionado(nome, matricula, valorDasVendas, percentual);
        funcionarios.add(funcionario);
        System.out.println("Funcionário comissionado cadastrado com sucesso!");
    }

    private void exibirFolhaDePagamento() {
        System.out.println("===== FUNCIONÁRIOS =====\n");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        System.out.println("Total de funcionários: " + funcionarios.size() + "\n");
        System.out.println("====================");
        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario.exibirDados() + "\n");
            System.out.println("====================");
        }

    }

    private String lerNome() {

        String nome;

        while (true) {
            System.out.print("Nome: ");
            nome = entrada.nextLine();

            if (nome == null || nome.trim().isEmpty()) {
                System.out.println("Nome inválido.");
            } else if (nome.matches(".*\\d.*")) {
                System.out.println("O nome não pode conter números.");
            } else {
                return nome;
            }
        }
    }

    private double lerEntradaDouble(String mensagem) {
        double num;

        while (true) {
            System.out.print(mensagem);
            if (entrada.hasNextDouble()) {
                num = entrada.nextDouble();
                entrada.nextLine();

                if (num >= 0) {

                    return num;
                } else {
                    System.out.println("Valor inválido, Digite um número maior ou igual a 0.");
                }

            } else {
                System.out.println("Somente números, tente novamente.");
                entrada.nextLine();
            }
        }

    }

    private int lerEntradaInt(String mensagem) {
        int num;

        while (true) {
            System.out.print(mensagem);
            if (entrada.hasNextInt()) {
                num = entrada.nextInt();
                entrada.nextLine();

                if (num >= 0) {
                    return num;
                } else {
                    System.out.println("Valor inválido, Digite um número maior ou igual a 0.");

                }

            } else {
                entrada.nextLine();
                System.out.println("Somente números, tente novamente.");
            }
        }

    }

    private boolean matriculaExiste(int matricula) {
        for (Funcionario f : funcionarios) {

            if (f.getMatricula() == matricula) {
                System.out.println("Essa matrícula já está cadastrada!");
                return true;
            }
        }

        return false;
    }

}
