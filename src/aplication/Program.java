package aplication;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxServices;
import model.services.RentalService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Enter the rent data: ");
        System.out.print("Car model: ");
        String carModel = t.nextLine();
        System.out.print("Start (dd/MM/yyyy hh:mm): ");
        LocalDateTime start = LocalDateTime.parse(t.nextLine(),dtf);
        System.out.print("End (dd/MM/yyyy hh:mm): ");
        LocalDateTime end = LocalDateTime.parse(t.nextLine(),dtf);

        CarRental cr = new CarRental(start,end,new Vehicle(carModel));

        System.out.print("Price per hour: ");
        double pricePerHour = t.nextDouble();
        System.out.print("Price per day: ");
        double pricePerDay = t.nextDouble();

        RentalService rentalService = new RentalService(pricePerHour,pricePerDay,new BrazilTaxServices());
        rentalService.processInvoice(cr);

        System.out.println("Invoice: ");
        System.out.println("Basic Payment: " + String.format("%.2f",cr.getInvoice().getBasicPayment()));
        System.out.println("Tax: " + String.format("%.2f",cr.getInvoice().getTax()));
        System.out.println("Total payment: " + String.format("%.2f",cr.getInvoice().getTotalPayment()));



    }
}
