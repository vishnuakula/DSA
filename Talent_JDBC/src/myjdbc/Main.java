package myjdbc;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogicforDbConnection loginService = new LogicforDbConnection();

        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            boolean success = loginService.tryLogin(password);

            if (success) {
                break;
            } else {
                attempts--;
                System.out.println("Remaining Attempts: " + attempts);
            }

            if (attempts == 0) {
                System.out.println("No attempts left! Access Blocked.");
            }
        }

        sc.close();
    }
}
