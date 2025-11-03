import Service.AdminService;
import Service.AdminServiceImpl;
import Service.QuizService;
import Service.QuizServiceImpl;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuizService userService = new QuizServiceImpl();
        AdminService adminService = new AdminServiceImpl();

        System.out.println("===== Welcome to the Online Quiz Application =====");
        System.out.print("Are you an Admin or User: ");
        String role = sc.nextLine().trim().toLowerCase();

        if (role.equals("admin")) {
            System.out.print("Enter Admin Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Admin Password: ");
            String password = sc.nextLine();

            if (adminService.validateAdmin(username, password)) {
                adminService.adminMenu();
            } else {
                System.out.println("Invalid Admin Credentials!");
            }
        } else if (role.equals("user")) {
            userService.startQuiz();
        } else {
            System.out.println("userInvalid Option! Exiting...");
        }
    }
}
