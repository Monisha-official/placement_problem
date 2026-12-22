package string;

import java.util.*;

public class password_matches {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter password:");

        String password = sc.nextLine();

        if(password.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%!&*])\\S{8,}")) {

            System.out.println("valid");

        }
        else {

            System.out.println("invalid");

        }
    }
}