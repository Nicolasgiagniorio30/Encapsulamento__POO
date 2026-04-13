public class Aluno {
    private String nome;
    private int nivel;
    private int pontos;

    

    public Aluno(String nome) {
        this.nome = nome;
        this.nivel = 1;
        this.pontos = 0;
        
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    
    public void ganharPontos(int quantidade){
       this.pontos += quantidade;
        atualizarNivel();
    }
    private void atualizarNivel(){
        this.nivel = (pontos / 100) +1;
    }
     public void exibirStatus(){
            System.out.println("Nome: "+this.nome);
            System.out.println("Pontos: "+pontos);
            System.out.println("Nível: "+this.nivel);
        }

}
