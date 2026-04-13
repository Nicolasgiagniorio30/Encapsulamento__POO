public class Principal{
    public static void main(String[] args){
    Veiculo veiculo1 = new Veiculo("Gol", "ABC-1234", 2020);
    System.out.println("Veículo cadastrado:");
        System.out.println("Modelo: " + veiculo1.getModelo());
        System.out.println("Placa: " + veiculo1.getPlaca());
        System.out.println("Ano: " + veiculo1.getAno());

    veiculo1.exibirCadastro();    



    }
}
