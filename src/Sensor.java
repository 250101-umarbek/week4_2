class Sensor {
    String location;
    double reading;

    public Sensor(String location, double reading) {
        this.location = location;

        if (reading < -50.0 || reading > 50.0) {
            this.reading = 0.0;
        } else {
            this.reading = reading;
        }
    }
}
