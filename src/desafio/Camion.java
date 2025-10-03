
package desafio;

public class Camion extends Vehiculo implements ITransportable {
    double capacidadCarga;

    public Camion(double capacidadCarga, String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void arrancar() {
        System.out.println("el camion "+marca+" esta encendiendo su motor diesel");
    }

    @Override
    public void detener() {
         System.out.println("el camion "+marca+" ha frenado completamente");
    }
    
    @Override
    public void capacidadTransporte() {
        System.out.println("capacidad de transporte: 10");
    }

    @Override
    public void info() {
    }
    
    
}
