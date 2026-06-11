package reto_sensores;

public class CoffeeMachine implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Cafetera encendida");
    }

    @Override
    public void turnOff() {
        System.out.println("Cafetera apagada");
    }
}
