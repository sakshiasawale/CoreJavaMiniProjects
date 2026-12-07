
package com.usermanagement.util;

public class Validators {

  
    public static boolean validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < name.length(); i++) {

            char ch = name.charAt(i);

            if (!Character.isLetter(ch) && ch != ' ') {

                return false;
            }
        }

        return true;
    }

  
    public static boolean validateAddress(String address) {

        return address != null && !address.trim().isEmpty();
    }

   
    public static boolean validateMobile(String mobile) {

        if (mobile == null || mobile.length() != 10) {
            return false;
        }

        if (mobile.charAt(0) < '6' || mobile.charAt(0) > '9') {
            return false;
        }

        for (int i = 0; i < mobile.length(); i++) {

            if (!Character.isDigit(mobile.charAt(i))) {
                return false;
            }
        }

        return true;
    }


    public static boolean validateAadhaar(String aadhaar) {

        if (aadhaar == null || aadhaar.length() != 12) {
            return false;
        }

        for (int i = 0; i < aadhaar.length(); i++) {

            if (!Character.isDigit(aadhaar.charAt(i))) {
                return false;
            }
        }

        return true;
    }

 
    public static boolean validatePan(String pan) {

        if (pan == null || pan.length() != 10) {
            return false;
        }

        for (int i = 0; i < 5; i++) {

            if (!Character.isUpperCase(pan.charAt(i))) {
                return false;
            }
        }

        for (int i = 5; i < 9; i++) {

            if (!Character.isDigit(pan.charAt(i))) {
                return false;
            }
        }

        if (!Character.isUpperCase(pan.charAt(9))) {
            return false;
        }

        return true;
    }

 
    public static boolean validateEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');

        if (at <= 0 || dot <= at + 1 ||
                dot == email.length() - 1) {

            return false;
        }

        return true;
    }
    
    public static boolean validateBalance(double balance) {

        if (balance > 500) {
            return true;
        }

        return false;
    }
}
