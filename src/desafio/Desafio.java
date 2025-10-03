
package desafio;

public class Desafio {

    public static void main(String[] args) {
        Moto moto = new Moto("deportivo","suzuki","V-STORM 160",2022); 
        Coche coche = new Coche(4, "BMW","M4 Gran Coupe",2019);
        Camion camion = new Camion(10,"Volvo","FM",2021);
        moto.arrancar();
        moto.detener();
        moto.info();
        moto.capacidadTransporte();
        System.out.println("                     ");
        coche.arrancar();
        coche.detener();
        coche.info();
        coche.capacidadTransporte();
        coche.numPuertas();
        System.out.println("                       ");
        camion.arrancar();
        camion.detener();
        camion.capacidadTransporte();
        
    }
    
}
