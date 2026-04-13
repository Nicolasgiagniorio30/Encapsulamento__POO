public class Conta {
    private double saldo;
    private String titular;

    public Conta (String titular){
        this.titular = titular;
        this.saldo = 0;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if (valor < 0) {
            System.out.println("Valores negativos não podem ser depositados!! \nSaldo: "+saldo);
        }
        else{
        this.saldo += valor;
        }
    }
    public void sacar(double valor){
        if (this.saldo > valor) {
            this.saldo -= valor;
            System.out.println("Impossivel de sacar, saldo menor que valor de saque. \nSaldo - "+saldo);
        }
    }
    public void exibirSaldo(){
        System.out.println("Seu saldo atual é "+saldo);
    }
}
