import java.util.ArrayList;

public class Filme {
    private String titulos;
    private ArrayList<Integer> avaliacoes;

    
    public Filme(String titulos){
        this.titulos = titulos;
        this.avaliacoes = new ArrayList<>();
    }
    
    public String getTitulos() {
        return titulos;
    }


    public void adicionarAvaliacao(int nota){
        
        if(nota >=1 && nota<=5){
            System.out.println("Avaliação adicionada com sucesso");
            avaliacoes.add(nota);
        }else{
            System.out.println("Avalie o filme somente com notas entre 1 e 5");
            
        }
    }
    public double exibirMediaAvaliacao(){
        int soma = 0;
        for(int nota : avaliacoes){
            soma += nota;
        }
        return (double)soma/avaliacoes.size();
    }
}
