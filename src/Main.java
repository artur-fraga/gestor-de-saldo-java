import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("===============");
        System.out.println("GESTOR DE SALDO");
        System.out.println("===============");

        while (true) {
            System.out.println("");
            System.out.println("[1] para depositar dinheiro.");
            System.out.println("[2] para sacar dinheiro.");
            System.out.println("[3] para verificar status da conta");
            System.out.println("");
            System.out.print("OPÇÃO DESEJADA:");
            String opcao = entrada.next();

            switch (opcao) {
                case "1":
                    System.out.print("Valor a ser depositado: R$");
                    double deposito = entrada.nextDouble();
                    Conta.depositarValor(deposito);
                    break;
                case "2":
                    System.out.print("Valor a ser sacado: R$");
                    double saque = entrada.nextDouble();
                    Conta.sacarValor(saque);
                    break;
                case "3":
                    System.out.println(Conta.verificarSituacao());
                    System.out.println("Saldo de R$" + Conta.getSaldo());
                    break;
                default:
                    System.out.println("OPÇÃO INVÁLIDA");
                    break;
            }

            System.out.print("Deseja outra opção? [s] [n] ");
            String resposta = entrada.next();
            if (resposta.equals("n")){
                System.out.println("ENCERRANDO GESTOR DE SALDO");
                break;
            }

            
        }

        entrada.close();
    }
}
