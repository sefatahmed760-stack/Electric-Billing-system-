import java.util.Scanner;

class Customer {
    private String name;
    private double units;

    public Customer(String name, double units) {
        this.name = name;
        this.units = units;
    }

    public String getName() {
        return name;
    }

    public double getUnits() {
        return units;
    }
}

class Billing {
    private Customer customer;
    private double demandCharge = 150.0;

    public Billing(Customer customer) {
        this.customer = customer;
    }

    public double calculateEnergyCharge() {
        double units = customer.getUnits();

        if (units <= 100) {
            return units * 5;
        } else if (units <= 300) {
            return (100 * 5) + ((units - 100) * 7);
        } else {
            return (100 * 5) + (200 * 7) + ((units - 300) * 10);
        }
    }

    public double calculateTotalBill() {
        return calculateEnergyCharge() + demandCharge;
    }

    public void displayBill() {
        System.out.println("\n===== ELECTRIC BILL =====");
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Units Used    : " + customer.getUnits());
        System.out.println("Energy Charge : " + calculateEnergyCharge() + " Taka");
        System.out.println("Demand Charge : " + demandCharge + " Taka");
        System.out.println("Total Bill    : " + calculateTotalBill() + " Taka");
    }
}

public class ElectricBillingSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();

        System.out.print("Enter Units Consumed: ");
        double units = input.nextDouble();

        Customer customer = new Customer(name, units);
        Billing bill = new Billing(customer);

        bill.displayBill();

        input.close();
    }
}