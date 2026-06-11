package reto_sensores;

public class Server implements Switchable, Monitorable {

    @Override
    public void turnOn() {
        System.out.println("Servidor encendido");
    }

    @Override
    public void turnOff() {
        System.out.println("Servidor apagado");
    }

    @Override
    public String getStatus() {
        return "Uso actual de CPU: 65%";
    }
}
