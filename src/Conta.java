public class Conta {
    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public boolean depositarValor(double valor){
        if (valor <= 0){
            return false;
        }
        saldo += valor; 
        return true;
    }

    public boolean sacarValor (double valor){
        if (valor > getSaldo()){
            return false; 
        }
        saldo -= valor;
        return true;
    }

    public boolean verificarSituacao(){
        if (getSaldo()<=0){
            return false;            
        }
        return true;
    }
}