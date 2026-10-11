public class Conta {
    private static double saldo;

    public static double getSaldo() {
        return saldo;
    }

    public static void depositarValor(double valor){
        if (valor<=0){
            System.out.println("ERRO");
        } else {
            saldo += valor;
            System.out.println("SALDO ATUALIZADO");
            System.out.println("Valor depositado: R$" + valor);
            
        }
    }

    public static void sacarValor (double valor){
        saldo -= valor;
        System.out.println("SALDO ATUALIZADO");
        System.out.println("Valor sacado: R$" + valor);
    }

    public static String verificarSituacao(){
        if (saldo>0){
            return "Saldo Positivo";
        } else if (saldo == 0) {
            return "Saldo zerado";            
        } else {
            return "Saldo Negativo";
        }
    }
}
