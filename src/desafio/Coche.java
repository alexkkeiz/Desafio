
package desafio;

public class Coche extends Vehiculo implements ITransportable {
    int numeroPuertas;

    public Coche(int numeroPuertas, String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }


    @Override
    public void arrancar() {
        System.out.println("coche "+marca+" esta arrancando");
    }

    @Override
    public void detener() {
        System.out.println("coche "+marca+" esta deteniendose");
    }

    @Override
    public void capacidadTransporte() {
       int capacidadTransporte = 5;
        System.out.println("capacidad de transporte: "+capacidadTransporte);
       
    }

    @Override
    public void info() {
        System.out.println("marca: "+marca+", modelo: "+modelo+", anio: "+anio);
    }
    
    public void numPuertas(){
        System.out.println("numero de puertas: 4");
    }
}
