package com.pluralsight;

import java.util.Scanner;

public class AddressGenerator {
    public static void main(String[] args) {
        StringBuilder billingAddress = new StringBuilder();
        StringBuilder shippingAddress = new StringBuilder();

        System.out.println("Please provide the following information:");
        String name = getInput( "Full name: ");
        String billingStreet = getInput( "Billing Street: ");
        String billingCity = getInput( "Billing City: ");
        String billingState = getInput("Billing State: ");
        String billingZip = getInput("Billing Zip: ");

        String shippingStreet = getInput("Shipping Street: ");
        String shippingCity = getInput("Shipping City: ");
        String shippingState = getInput("Shipping State: ");
        String shippingZip = getInput("Shipping Zip: ");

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

    public static String getInput( String prompt) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(prompt);
        return scanner.nextLine();
    }

}