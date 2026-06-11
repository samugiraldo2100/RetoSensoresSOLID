package reto_sensores;

public class Sensor {

    private final Monitorable device;

    public Sensor(Monitorable device) {
        this.device = device;
    }

    public void monitor() {
        System.out.println(device.getStatus());
    }
}
