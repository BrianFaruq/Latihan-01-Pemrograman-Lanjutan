import java.util.Scanner;

public class MainCar {
    public static void main(String[] args) {
        Car car = new Car();
        Scanner sc= new Scanner(System.in);

        System.out.print("Set the car's brand: ");
        String brand = sc.nextLine();

        System.out.print("Set the car's color: ");
        String color = sc.nextLine();

        System.out.print("Set the car's speed: ");
        int speed = sc.nextInt();

        car.setBrand(brand);
        car.setColor(color);
        car.setTopSpeed(speed);

        System.out.println("Brand: "+ car.getBrand());
        System.out.println("Color: "+car.getColor());
        System.out.println("Speed: "+car.getTopSpeed());
        
        car.tambahKecepatan(sc.nextInt());
        car.kurangiKecepatan(sc.nextInt());
        car.stop();
    }
}

class Car {
    private String brand;
    private String color;
    private int topSpeed;
    
    String getBrand(){
        return this.brand;    
    }
    
    String getColor(){
        return this.color;
    }
    
    int getTopSpeed(){
        return this.topSpeed;
    }
    void setBrand(String addBrand){
        this.brand = addBrand;
    }
    
    void setColor(String addColor){
        this.color = addColor;
    }
    void setTopSpeed(int addTopSpeed){
        this.topSpeed = addTopSpeed;
    }

    void tambahKecepatan(int add){
        this.topSpeed += add;
        System.out.println("Current speed: "+ getTopSpeed());
    }
    
    void kurangiKecepatan(int subtract){
        if (this.topSpeed-subtract <= 0){
            stop();
        }else{
            this.topSpeed-=subtract;
        }
        System.out.println("Current speed: "+ getTopSpeed());
    }

    void stop(){
        this.topSpeed=0;
        System.out.println("The car has been stopped");
    }
}