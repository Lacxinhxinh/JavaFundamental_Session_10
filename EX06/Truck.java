package Session10.EX06;

public class Truck extends MotorVehicle {
    @Override
    public void startEngine() {
        System.out.println("Khởi động xe tải...");
    }

    public void loadCargo(){
        System.out.println("Bốc hàng lên xe!");
    }
}