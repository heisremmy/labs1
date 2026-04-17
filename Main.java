public class Main {
    public static void main(String[] args) {

        Sedan s1 = new Sedan("Toyota", 120);

        
        s1.display();
        s1.startEngine();
        s1.fuelType("Petrol");

        
        s1.accelerate();

        
        s1.accelerate(30);

        s1.stop();
        s1.gas();
    }
}