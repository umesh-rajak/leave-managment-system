package connection;

import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CreateToken {

    public static String encrypt(String data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(data.getBytes("UTF-8"));

  
        StringBuilder hexString = new StringBuilder();
        for (byte b : digest) {
            hexString.append(String.format("%02x", b));
        }

        return hexString.toString();
    }

    public static String mergeThree(String a, String b, String c) {
        String result = String.join("-", b, a, c);
        System.out.println("Merged Token: " + result);
        return result;
    }

    public static void main(String[] args) {
        String empType = "E";
        String emp = "1953";

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = today.format(formatter);

        String tmp = emp + formattedDate;
        
        System.out.println(tmp);

        String time = null;
        try {
            time = CreateToken.encrypt(tmp);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("MD5 Hashed Date: " + time);

        String before = mergeThree(emp, empType, time);
        System.out.println("URL form is: " + before);

        String[] str = before.split("\\-");

        if (str.length == 3) {
            System.out.println("Parsed Token:");
            System.out.println("Value 1: " + str[0]); // empType
            System.out.println("Value 2: " + str[1]); // emp
            System.out.println("Value 3 (MD5 hash): " + str[2]); // hashed date
        } else {
            System.out.println("Invalid token format.");
        }
    }
}