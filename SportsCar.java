class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("SportsCar accelerating VERY fast");
    }

    @Override
    void stop() {
        System.out.println("SportsCar stopping");
    }

    @Override
    void gas() {
        System.out.println("SportsCar uses premium petrol");
    }

    @Override
    public void startEngine() {
        System.out.println("SportsCar engine started");
    }

    @Override
    public void fuelType(String type) {
        System.out.println("SportsCar fuel type: " + type);
    }
}