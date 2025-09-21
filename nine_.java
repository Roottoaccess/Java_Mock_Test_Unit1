interface Vehical{
    public void start();
    public void stop();
}

class Bike implements Vehical{
    public void start(){
        System.out.println("Bike is started.......");
    }
    public void stop(){
        System.out.println("Bike is stopped......");
    }
}
class Car implements Vehical{
    public void start(){
        System.out.println("Car is started.......");
    }
    public void stop(){
        System.out.println("Car is stopped......");
    }
}

public class nine_ {
    public static void main(String[] args) {
        // Interface Vehicle with start(), stop(). Implement in Car and Bike.
        Bike obj = new Bike();
        obj.start(); obj.stop();
        Car obj1 = new Car();
        obj1.start(); obj1.stop();
    }
}
