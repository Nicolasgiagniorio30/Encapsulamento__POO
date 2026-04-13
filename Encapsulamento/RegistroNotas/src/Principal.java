public class Principal {
    public static void main(String[] args){
        Disciplina disciplina = new Disciplina("Economia");
        disciplina.adicionarNota(5);
        disciplina.adicionarNota(12);
        disciplina.adicionarNota(-1);
        disciplina.adicionarNota(7.9);
        disciplina.adicionarNota(10);
        disciplina.adicionarNota(4);
        disciplina.adicionarNota(9.5);

        System.out.println("Total de notas Válidas: "+disciplina.contarNotasValidas());
        System.out.printf("Média em %s:  %.2f\n",disciplina.getDisciplina(), disciplina.calcularMedia());
    
    }
}
