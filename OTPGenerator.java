package utils;

import java.util.Random;

public class OTPGenerator {
    public static int generateOTP() {
        return 100000 + new Random().nextInt(900000);
    }
}
