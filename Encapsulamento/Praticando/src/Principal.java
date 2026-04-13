public class Principal {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Nicolas", 7500);
        funcionario1.setCargo("Gerente de Projetos");

        Funcionario funcionario2 = new Funcionario("João", 8500);
        funcionario2.setCargo( "Desenvolvedor"); 

        System.out.println("Funcionario tem o cargo " + funcionario1.getCargo());
        System.out.println("Funcionario tem o nome " + funcionario1.getNome());
        System.out.println("Funcionario tem o Salario " + funcionario1.getSalario());

       
        funcionario1.reajustarSalario(5);
        funcionario1.reajustarSalario(10);
        funcionario1.exibirInformacoes();

    }
}
