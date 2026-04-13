public class Principal{
    public static void main(String[] args) {
       Produto produto1 = new Produto();
       produto1.setNome("Mouse");
       produto1.setPreco(39.00);
    
       System.out.println("Nome: "+produto1.getNome()+ "\nValor: " +produto1.getPreco());
    }
}
