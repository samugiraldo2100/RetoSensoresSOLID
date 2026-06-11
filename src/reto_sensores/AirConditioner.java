package reto_sensores;

public class AirConditioner implements Switchable, Monitorable {

    @Override
    public void turnOn() {
        System.out.println("Aire acondicionado inteligente encendido");
    }

    @Override
    public void turnOff() {
        System.out.println("Aire acondicionado inteligente apagado");
    }

    @Override
    public String getStatus() {
        return "Temperatura ambiente: 22°C";
    }
}