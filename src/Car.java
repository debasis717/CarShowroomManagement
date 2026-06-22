public class Car {

    private String carId;
    private String carName;
    private String color;
    private String fuelType;
    private double price;
    private String transmission;
    private int stock;

    public Car(String carId,
               String carName,
               String color,
               String fuelType,
               double price,
               String transmission,
               int stock) {

        this.carId = carId;
        this.carName = carName;
        this.color = color;
        this.fuelType = fuelType;
        this.price = price;
        this.transmission = transmission;
        this.stock = stock;
    }

    public String getCarId() {
        return carId;
    }

    public String getCarName() {
        return carName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void reduceStock() {
        stock--;
    }

    @Override
    public String toString() {

        return "\nCar ID      : " + carId +
                "\nCar Name    : " + carName +
                "\nColor       : " + color +
                "\nFuel Type   : " + fuelType +
                "\nPrice       : ₹" + price +
                "\nTransmission: " + transmission +
                "\nStock       : " + stock;
    }
}