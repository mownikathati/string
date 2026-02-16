import java.util.Random;
import java.util.Scanner;

public class OTPVerification {
    public static void main(String[] args) {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);

        System.out.println("Generated OTP: " + otp);  // In real apps, send via SMS/Email

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter OTP: ");
        int userOtp = sc.nextInt();

        if (userOtp == otp) {
            System.out.println("OTP Verified Successfully!");
        } else {
            System.out.println("Invalid OTP!");
        }

        sc.close();
    }
}

