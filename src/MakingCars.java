public class MakingCars {
    public static void main(String[] args) {
            Car car1 = new Car();// We have created one car i.e car1 from the class Car
            car1.brand = "Mahindra";
            car1.color = "Blue";
            car1.speed = 100;
            car1.accelerate(50);
            System.out.println(car1.speed);
            System.out.println(car1);
    }
}
