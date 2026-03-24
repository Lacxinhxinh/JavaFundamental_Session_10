package Session10.EX06;

import java.util.Random;
import java.util.Scanner;

public class VehicleApp {
    public static void main(String[] args) {
        int choose;
        Scanner sc = new Scanner(System.in);
        Random r = new  Random();

        MotorVehicle[] list = new MotorVehicle[100];
        int total = 0;

        while (true) {
            System.out.println("============= VEHICLE MANAGEMENT MENU ============");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra overriding: startEngine()");
            System.out.println("3. Kiểm tra overload: move()");
            System.out.println("4. Kiểm tra đa hình runtime (mảng Vehicle[]");
            System.out.println("5. Gọi các hành vi đặc trưng theo loại");
            System.out.println("6. Thêm phương tiện mới (Car/Motorcycle/Truck)");
            System.out.println("0. Thoát");
            System.out.println("=============================================");
            System.out.println("Lựa chọn của bạn: ");
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    //Hien thi thong tin tat ca vehicle:
                    if (total == 0) {
                        System.out.println("Chưa có phương tiện nào!");
                    } else {
                        System.out.println("Thông tin các phương tiện: ");
                        for(int i = 0; i < total; i++){
                            list[i].showInfo();
                        }
                    }
                    break;
                case 2:
                    System.out.println("Kiểm tra overriding: ");
                    for(int i = 0; i < total; i++){
                        list[i].startEngine();
                    }
                    break;
                case 3:
                    System.out.println("Kiểm tra overloading: ");
                    for(int i = 0; i < total; i++){
                        list[i].move();
                        list[i].move(10+r.nextInt(150));
                    }
                    break;
                case 4:
                    for(int i = 0; i < total; i++){
                        list[i].startEngine();
                    }
                    break;
                case 5:
                    System.out.println("Hành vi đặc trưng: ");
                    for(int i = 0; i < total; i++){
                        if(list[i] instanceof Car){
                            Car car = (Car) list[i];
                            car.openTrunk();
                        }
                        if(list[i] instanceof Motorcycle){
                            Motorcycle motorcycle = (Motorcycle) list[i];
                            motorcycle.doWheelie();
                        }
                        if(list[i] instanceof Truck){
                            Truck truck = (Truck) list[i];
                            truck.loadCargo();
                        }
                    }
                    break;
                case 6:
                    System.out.println("Chọn phương tiện cần thêm (1-Car|2-Motorcycle|3-Truck): ");
                    int typeIns = Integer.parseInt(sc.nextLine());
                    switch (typeIns) {
                        case 1:
                            Car car = new Car();
                            System.out.println("Nhập hãng ô tô: ");
                            car.setBrand(sc.nextLine());
                            System.out.println("Nhập năm sản xuất: ");
                            car.setYear(Integer.parseInt(sc.nextLine()));
                            System.out.println("Nhập loại nhiên liệu: ");
                            car.setFuelType(FuelType.valueOf(sc.nextLine()));
                            list[total++] = car;
                            break;
                        case 2:
                            Motorcycle motorcycle = new Motorcycle();
                            System.out.println("Nhập hãng xe máy: ");
                            motorcycle.setBrand(sc.nextLine());
                            System.out.println("Nhập năm sản xuất: ");
                            motorcycle.setYear(Integer.parseInt(sc.nextLine()));
                            System.out.println("Nhập loại nhiên liệu: ");
                            motorcycle.setFuelType(FuelType.valueOf(sc.nextLine()));
                            list[total++] = motorcycle;
                            break;
                        case 3:
                            Truck truck = new Truck();
                            System.out.println("Nhập hãng xe tải: ");
                            truck.setBrand(sc.nextLine());
                            System.out.println("Nhập năm sản xuất: ");
                            truck.setYear(Integer.parseInt(sc.nextLine()));
                            System.out.println("Nhập loại nhiên liệu: ");
                            truck.setFuelType(FuelType.valueOf(sc.nextLine()));
                            list[total++] = truck;
                            break;
                        default:
                            System.out.println("Chọn kiểu phương tiện cần thêm không đúng");
                    }
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn menu không đúng");
            }
        }
    }
}