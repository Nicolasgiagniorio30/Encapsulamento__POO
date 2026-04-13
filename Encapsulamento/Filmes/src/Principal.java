public class Principal {
    public static void main(String[] args){
       Filme matrix = new Filme("Matrix");
    
        matrix.adicionarAvaliacao(5);
        matrix.adicionarAvaliacao(4);
        matrix.adicionarAvaliacao(2);
     
    
        System.out.printf("Média de avaliações para %s: %.2f\n", matrix.getTitulos(), matrix.exibirMediaAvaliacao());
    }
}
