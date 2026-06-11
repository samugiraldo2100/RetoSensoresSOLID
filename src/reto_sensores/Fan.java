package reto_sensores;

public class Fan implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Ventilador encendido");
    }

    @Override
    public void turnOff() {
        System.out.println("Ventilador apagado");
    }
}
