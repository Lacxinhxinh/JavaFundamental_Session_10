package Session10.EX06;

public class MotorVehicle extends Vehicle {
    private FuelType fuelType;

    public MotorVehicle() {
    }

    public MotorVehicle(String brand, int year, FuelType fuelType) {
        super(brand, year);
        this.fuelType = fuelType;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public void showInfo() {
        System.out.println("------------------");
        super.showInfo();
        System.out.println("\t Fuel type: " + fuelType);
    }
}
