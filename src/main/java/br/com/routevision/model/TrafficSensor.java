package br.com.routevision.model;

public class TrafficSensor extends Sensor {

    public TrafficSensor() {
        super("Sensor de Tráfego");
    }

    @Override
    public Integer coletarDados() {
        return 85;
    }
}