package com.example.loggin_system.Utils;

public class EmailUtils {

    public static boolean regexEmailValidationPattern(String email) {

        String regex = "([a-zA-Z0-9]+(?:[._*0][a-zA-Z0-9]+)*)@([a-zA-Z0-9]+(?:[.-][a-zA-Z0-9]+)*[.][a-zA-Z]{2,})";

        if (email.matches(regex)) {
            return true;
        }

        return false;

    }

}
