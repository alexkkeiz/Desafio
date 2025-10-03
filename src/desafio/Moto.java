
package desafio;

public class Moto extends Vehiculo implements ITransportable {
    String tipo;

    public Moto(String tipo, String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.tipo = tipo;
    }

    @Override
    public void arrancar() {
        System.out.println("moto "+marca+" esta rugiendo");
    }

    @Override
    public void detener() {
        System.out.println("moto "+marca+" esta deteniendose");
    }

    @Override
    public void info() {
       System.out.println("marca: "+marca+", modelo: "+modelo+", anio: "+anio+", tipo "+tipo);
    }

    @Override
    public void capacidadTransporte() {
        System.out.println("capacidad de transporte: 2");
    }
    
    
}
