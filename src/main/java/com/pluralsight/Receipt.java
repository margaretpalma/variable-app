package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {
        String itemName = "Cakes";
        double cakeCost = 22.25;
        int cakeQuantity = 3;

            System.out.println("You bought " + cakeQuantity + " " + itemName + " " + "for " + "$" + cakeCost * cakeQuantity + "!!");
        }
    }
