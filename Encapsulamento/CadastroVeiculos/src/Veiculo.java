public class Veiculo {

    private String modelo;
    private String placa;
    private int ano;

    public String getModelo() {
        return modelo;
    }
    public String getPlaca() {
        return placa;
    }
    public int getAno() {
        return ano;
    }

    

    public Veiculo(String modelo, String placa, int ano) {
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
    }
    public void exibirCadastro(){
        System.out.printf("Veículo cadastrado: \nModelo: %s \nPlaca: %s \nAno: %s",modelo, placa, ano );
    }
 
}
