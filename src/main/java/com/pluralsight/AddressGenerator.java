package com.pluralsight;

import java.util.Scanner;

public class AddressGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder billingAddress = new StringBuilder();
        StringBuilder shippingAddress = new StringBuilder();

        System.out.println("Please provide the following information:");
        String name = getInput(scanner, "Full name: ");
        String billingStreet = getInput(scanner, "Billing Street: ");
        String billingCity = getInput(scanner, "Billing City: ");
        String billingState = getInput(scanner, "Billing State: ");
        String billingZip = getInput(scanner, "Billing Zip: ");

        String shippingStreet = getInput(scanner, "Shipping Street: ");
        String shippingCity = getInput(scanner, "Shipping City: ");
        String shippingState = getInput(scanner, "Shipping State: ");
        String shippingZip = getInput(scanner, "Shipping Zip: ");

        billingAddress.append(billingStreet).append("\n");
        billingAddress.append(billingCity).append(", ");
        billingAddress.append(billingState).append(" ");
        billingAddress.append(billingZip);

        shippingAddress.append(shippingStreet).append("\n");
        shippingAddress.append(shippingCity).append(", ");
        shippingAddress.append(shippingState).append(" ");
        shippingAddress.append(shippingZip);

        String myBillingAddress = billingAddress.toString();
        String myShippingAddress = shippingAddress.toString();


        System.out.println();
        System.out.print(name + "\n");

        System.out.println();
        System.out.println("Billing Address: ");
        System.out.println(myBillingAddress);

        System.out.println();
        System.out.println("Shipping Address: ");
        System.out.println(myShippingAddress);

    }

    public static String getInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

}