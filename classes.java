class Car {
    String brand;
    String model;
    float price;

    public Car (String brand, String model,float price ){

        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void display_car(){
        System.out.println("Car brand: "+brand);
        System.out.println("Car model: "+model);
        System.out.println("Car price: "+price);
    }


}

public class classes {
    public static void main(String[] args) {
        
        Car car = new Car("Tesla", "Model S", 200000);
        Car dream_car = new Car("BMW", "E46 M3 CSL", 250000);

        car.display_car();

        dream_car.display_car();

    }

}
