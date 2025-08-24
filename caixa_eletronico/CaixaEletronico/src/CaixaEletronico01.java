import java.util.Locale;
import java.util.Scanner;

public class CaixaEletronico01 {

    
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in).useLocale(Locale.of("pt", "BR"));
    
    double saldo = 1000.00;

    System.out.println("--- BEM-VINDO AO CAIXA ELETRÔNICO JAVA! ---");
    System.out.printf("Seu saldo inicial e: R$ %.2f\n", saldo);
    System.out.println("------------------------------\n");

    System.out.println("--- MENU DE OPÇÕES ---");
    System.out.println("1 - Consultar Saldo");
    System.out.println("2 - Realizar Saque");
    System.out.println("3 - Realizar Deposito");
    System.out.println("4 - Sair");
    System.out.println("-------------------------\n");

    System.out.print("Digite a opção desejada (1-4): ");
    int opcao = scanner.nextInt();
    scanner.nextLine();


        switch (opcao) {
            case 1:
                System.out.println("\n--- CONSULTA DE SALDO ---");
                System.out.printf("Seu saldo atual e: R$ %.2f\n", saldo);
                break;
            case 2: 
                System.out.println("\n--- REALIZAR SAQUE ---");
                System.out.print("Digite o valor do saque: R$ ");
                double valorSaque = scanner.nextDouble();
                scanner.nextLine();

                if (valorSaque <= 0) {
                    System.out.println("Erro: O valor do saque deve ser maior que zero.");

                } else if (saldo >= valorSaque) {
                    saldo -= valorSaque;
                    System.out.println("Saque de R$" + String.format(Locale.of("pt", "BR"), "%.2f", valorSaque) + " realizado saque com sucesso!");
                    System.out.printf("Novo saldo: R$ %.2f\n", saldo);

                } else {
                    System.out.println("ERRO: Saldo insuficiente para realizar o saque.");
                    System.out.printf("Seu saldo atual é: R$ %.2f\n", saldo);   
                }    
                break;

            case 3: 
                System.out.println("\n--- REALIZAR DEPOSITO ---");
                System.out.print("Digite o valor do deposito: R$ ");
                double valorDeposito = scanner.nextDouble();
                scanner.nextLine();

                if (valorDeposito <= 0) {
                    System.out.println("ERRO: O valor de deposito deve ser maior que zero.");
                } else {
                    saldo += valorDeposito;
                    System.out.println("Deposito de R$ " + String.format(Locale.of("pt", "BR"), "%.2f", valorDeposito) + " realizado com sucesso!"); 
                    System.out.printf("Novo saldo: R$ %.2f\n", saldo);
                }
                break;    
            
            case 4:
                System.out.println("\n--- SAIR ---");
                System.out.println("Obrigado por usar nosso Caixa Eletrônico! Volte sempre!");
                break;
            default:
                System.out.println("\nERRO: Opção Invalida. Por favor, escolha um número de 1 a 4.");
                break;    
        }
        
        
        System.out.println("\n----------------------------------");
        System.out.println("Fim da operação.");

        scanner.close();

     }
}


 

