public class Car {
    String color;
    String brand;
    String model;
    int year;
    int speed;
    public void accelerate(int increment) {
        speed += increment;
    }
    public void brake(int decrement) {
        speed -= decrement;
    }
    @Override
    public String toString() {
        return "Brand:" + brand + ",Color:" + color + ",Speed:" + speed;
    }
}

// Note - This class Car is the blueprint which can be used to make as many cars as possible.