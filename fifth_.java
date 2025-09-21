class Animal{
    public void sound(){
        System.out.println("All the animals have a diffirent sounds.......");
    }
}

class Dog extends Animal{
    @Override
    public void sound(){
        System.out.println("Dog sounds like `Bhoww Bhoww`......");
    }
}

public class fifth_ {
    public static void main(String[] args) {
        // Program: Demonstrate method overriding with Animal and Dog classes.
        // Creating the object of the class Dog and Animal too....
        Animal obj = new Animal();
        obj.sound();
        Dog obj1 = new Dog();
        obj1.sound();
    }

}