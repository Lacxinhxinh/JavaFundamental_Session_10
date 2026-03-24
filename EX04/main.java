package Session10.EX04;

public class main {
    public static void main(String[] args) {
        Computer comp = new Computer();

        double basePrice = 1000.0;
        double tax = 100.0;
        double discount = 50.0;

        System.out.println("[Using basePrice only]");
        System.out.println("Final Price = " + comp.calculatePrice(basePrice));

        System.out.println("\n[Using basePrice + tax]");
        System.out.println("Final Price = " + comp.calculatePrice(basePrice, tax));

        System.out.println("\n[Using basePrice + tax + discount]");
        System.out.println("Final Price = " + comp.calculatePrice(basePrice, tax, discount));
    }

}
