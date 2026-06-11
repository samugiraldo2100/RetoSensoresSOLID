package reto_sensores;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== DISPOSITIVOS NO MONITOREABLES ===");

        Switchable bulb = new LightBulb();
        Switch bulbSwitch = new Switch(bulb);
        bulbSwitch.operate();
        bulb.turnOff();

        Switchable fan = new Fan();
        Switch fanSwitch = new Switch(fan);
        fanSwitch.operate();
        fan.turnOff();

        Switchable coffeeMachine = new CoffeeMachine();
        Switch coffeeSwitch = new Switch(coffeeMachine);
        coffeeSwitch.operate();
        coffeeMachine.turnOff();

        System.out.println();
        System.out.println("=== DISPOSITIVOS MONITOREABLES ===");

        SmartFridge fridge = new SmartFridge();
        Switch fridgeSwitch = new Switch(fridge);
        fridgeSwitch.operate();

        Sensor fridgeSensor = new Sensor(fridge);
        fridgeSensor.monitor();
        fridge.turnOff();

        AirConditioner airConditioner = new AirConditioner();
        Switch airSwitch = new Switch(airConditioner);
        airSwitch.operate();

        Sensor airSensor = new Sensor(airConditioner);
        airSensor.monitor();
        airConditioner.turnOff();

        Server server = new Server();
        Switch serverSwitch = new Switch(server);
        serverSwitch.operate();

        Sensor serverSensor = new Sensor(server);
        serverSensor.monitor();
        server.turnOff();
    }
}