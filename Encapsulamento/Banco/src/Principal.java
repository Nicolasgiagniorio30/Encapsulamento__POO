public class Principal {
    public static void main(String[] args){
        Conta conta = new Conta("Nicolas");
         conta.depositar(1000.00);
        conta.sacar(800.00);
        conta.exibirSaldo();
    }
}
