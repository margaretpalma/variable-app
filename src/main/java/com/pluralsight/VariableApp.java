package com.pluralsight;

public class VariableApp {
        public static void main(String[] args) {
            // Question 1:
            // declare variables here
            String favoriteColor = "Lavender";  //string is a data type, for text, double quotes are used for strings
            int yearUpStart = 2025;          //int is the data type for whole numbers
            char middleInitial = 'A';       //char holds ONE character, its not a string so it doesnt use ""
            boolean havePets = false;       //false with a lowercase f, false is that i dont have pets
            String myMessage = "Plant a little happiness, let the roots run deep.";

            //Print statements with descriptive messages
                System.out.println("My favorite color is:" + " " + favoriteColor);
                System.out.println("I started Year Up in:" + " " + yearUpStart);
                System.out.println("My middle initial is:" + " " + middleInitial);
                System.out.println("Do I have Pets?"+ " " + havePets);
                System.out.println("A gentle reminder:" + " " + myMessage);

            // REPEAT FOR NEXT EXERCISE

        }
    }
