class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, int speed) {
        super(brand, speed);
    }

   
    @Override
    void accelerate() {
        System.out.println("Sedan accelerating smoothly");
    }

    
    void accelerate(int increment) {
        speed += increment;
        System.out.println("Sedan speed increased to " + speed);
    }

    @Override
    void stop() {
        System.out.println("Sedan stopping");
    }

    @Override
    void gas() {
        System.out.println("Sedan uses petrol");
    }

    @Override
    public void startEngine() {
        System.out.println("Sedan engine started");
    }

    @Override
    public void fuelType(String type) {
        System.out.println("Sedan fuel type: " + type);
    }
}
