abstract class Vehicle {
    String brand;
    int speed;

    
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    
    abstract void accelerate();
    abstract void stop();
    abstract void gas();

    
    public void display() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}