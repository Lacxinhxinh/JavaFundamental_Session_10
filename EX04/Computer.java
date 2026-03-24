package Session10.EX04;

public class Computer {
    double calculatePrice(double basePrice) {
        return basePrice;
    }

    // Tính theo giá gốc + thuế
    double calculatePrice(double basePrice, double tax) {
        return basePrice + tax;
    }

    // Tính theo giá gốc + thuế + giảm giá
    double calculatePrice(double basePrice, double tax, double discount) {
        return basePrice + tax - discount;
    }

}
