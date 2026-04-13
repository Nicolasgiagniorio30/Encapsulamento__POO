public class Bateria {
private int bateria;



public void setBateria(int bateria) {
    if (bateria >=0 && bateria <=100) {
        this.bateria = bateria;
    }
    
}

public void statusBateria(){
    if (bateria <20) {
        System.out.println("Bateria fraca");
    } else if(bateria >=21 && bateria <=79){
        System.out.println("Bateria OK!");
    }else{
        System.out.println("Bateria Cheia!!");
    }
}

}
