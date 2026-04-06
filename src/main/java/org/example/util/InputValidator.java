package org.example.util;

public class InputValidator {





    public static int validateInt(String input) throws Exception {





        try {

            return Integer.parseInt(input);
        } catch (NumberFormatException e) {


            throw new Exception("Invalid number!");
        }
    }






}
