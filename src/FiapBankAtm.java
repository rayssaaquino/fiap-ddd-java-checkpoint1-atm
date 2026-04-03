import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // pedindo o nome do cliente
        System.out.println("Bem-vindo(a) ao FIAP Bank!");
        System.out.println("Por favor, identifique-se para continuar.");

        String nomeCompleto = "";
        while (nomeCompleto.isEmpty()) {
            System.out.print("Nome completo: ");
            nomeCompleto = scanner.nextLine().trim();
            if (nomeCompleto.isEmpty()) {
                System.out.println("O nome não pode ser vazio. Tente novamente.");
            }
        }

        // pega só o primeiro nome pra saudar
        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("Olá, " + primeiroNome + "! Vamos cadastrar sua senha de acesso.");

        // exibe as regras antes do cadastro
        System.out.println("\nSua senha deve atender aos seguintes requisitos:");
        System.out.println("  - Mínimo de 8 caracteres");
        System.out.println("  - Pelo menos uma letra maiúscula");
        System.out.println("  - Pelo menos um número");
        System.out.println("  - Pelo menos um caractere especial: !@#$%^&*()-_+=?><");

        // cadastro da senha - tem que ser forte
        String regex = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
        String senhaCadastrada = "";

        while (true) {
            System.out.print("\nDefina uma senha segura: ");
            String senhaDigitada = scanner.nextLine();

            if (senhaDigitada.matches(regex)) {
                senhaCadastrada = senhaDigitada;
                System.out.println("Senha registrada com sucesso!");
                break;
            } else {
                System.out.println("Senha não atende aos requisitos. Tente novamente.");
            }
        }

        // login com no máximo 3 tentativas
        int tentativas = 0;
        boolean logado = false;

        System.out.println("Por favor, insira sua senha para acessar sua conta.");
        while (tentativas < 3) {
            System.out.print("Senha: ");
            String senhaLogin = scanner.nextLine();

            if (senhaLogin.equals(senhaCadastrada)) {
                logado = true;
                break;
            } else {
                tentativas++;
                System.out.println("Senha incorreta. Tentativa " + tentativas + " de 3.");
            }
        }

        if (!logado) {
            System.out.println("ACESSO BLOQUEADO. Entre em contato com o suporte do FIAP Bank.");
            return;
        }

        System.out.println("Acesso autorizado. Bem-vindo, " + primeiroNome + "!");

        // menu principal
        double saldo = 0.0;
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Realizar Depósito");
            System.out.println("3 - Realizar Saque");
            System.out.println("4 - Encerrar Sessão");
            System.out.print("Selecione uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número correspondente à opção desejada.");
                continue;
            }

            if (opcao == 1) {
                System.out.printf("Seu saldo disponível é: R$ %.2f\n", saldo);

            } else if (opcao == 2) {
                System.out.print("Informe o valor a ser depositado: R$ ");

                try {
                    double deposito = Double.parseDouble(scanner.nextLine());
                    if (deposito <= 0) {
                        System.out.println("Operação não permitida. O valor do depósito deve ser maior que zero.");
                    } else {
                        saldo = saldo + deposito;
                        System.out.printf("Depósito de R$ %.2f realizado com sucesso!\n", deposito);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Por favor, informe um valor numérico.");
                }

            } else if (opcao == 3) {
                System.out.print("Informe o valor a ser sacado: R$ ");

                try {
                    double saque = Double.parseDouble(scanner.nextLine());
                    if (saque <= 0) {
                        System.out.println("Operação não permitida. O valor do saque deve ser maior que zero.");
                    } else if (saque > saldo) {
                        System.out.println("Operação não realizada. Saldo insuficiente.");
                    } else {
                        saldo = saldo - saque;
                        System.out.printf("Saque de R$ %.2f realizado com sucesso!\n", saque);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Por favor, informe um valor numérico.");
                }

            } else if (opcao == 4) {
                System.out.println("Sessão encerrada. O FIAP Bank agradece a sua preferência. Até logo, " + primeiroNome + "!");

            } else {
                System.out.println("Opção inválida. Por favor, selecione uma das opções disponíveis.");
            }
        }

        scanner.close();
    }
}