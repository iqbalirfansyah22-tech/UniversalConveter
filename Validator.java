package UniversalConveter;

import java.math.BigInteger;

public class Validator {

    // Memvalidasi bilangan berdasarkan basis
    public static boolean isValid(
            String number, NumberSystem system) {

        if (number == null || number.trim().isEmpty()) {
            return false;
        }

        try {
            new BigInteger(
                    number.trim(),
                    system.getRadix());

            return true;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Memvalidasi pilihan menu
    public static boolean isValidChoice(
            int choice, int minimum, int maximum) {

        return choice >= minimum && choice <= maximum;
    }

}
