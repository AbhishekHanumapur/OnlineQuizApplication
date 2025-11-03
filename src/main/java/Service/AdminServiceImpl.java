package Service;

import DAO.*;
import Model.Questions;

import java.util.*;

public class AdminServiceImpl implements AdminService {
    private QuizDAO dao = new QuizDAOImpl();
    private AdminDAO adminDAO = new AdminDAOImpl();
    private QuizResultDAO resultDAO = new QuizResultDAOImpl();
    private Scanner sc = new Scanner(System.in);

    @Override
    public boolean validateAdmin(String username, String password) {
        return adminDAO.login(username, password);
    }

    @Override
    public void adminMenu() {
        while (true) {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. Add Question");
            System.out.println("2. Update Question");
            System.out.println("3. Delete Question");
            System.out.println("4. View All Model.Questions");
            System.out.println("5. View User Scores");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter question text: ");
                    String text = sc.nextLine();
                    System.out.print("Option A: "); String a = sc.nextLine();
                    System.out.print("Option B: "); String b = sc.nextLine();
                    System.out.print("Option C: "); String c = sc.nextLine();
                    System.out.print("Option D: "); String d = sc.nextLine();
                    System.out.print("Correct Option (A/B/C/D): "); char correct = sc.nextLine().toUpperCase().charAt(0);
                    dao.addQuestion(new Questions(0, text, a, b, c, d, correct));
                    System.out.println("Question Added!");
                    break;

                case 2:
                    System.out.print("Enter Question ID to Update: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("New Question Text: ");
                    String newText = sc.nextLine();
                    System.out.print("Option A: "); String na = sc.nextLine();
                    System.out.print("Option B: "); String nb = sc.nextLine();
                    System.out.print("Option C: "); String nc = sc.nextLine();
                    System.out.print("Option D: "); String nd = sc.nextLine();
                    System.out.print("Correct Option: "); char ncorrect = sc.nextLine().toUpperCase().charAt(0);
                    dao.updateQuestion(new Questions(id, newText, na, nb, nc, nd, ncorrect));
                    System.out.println("Question Updated!");
                    break;

                case 3:
                    System.out.print("Enter Question ID to Delete: ");
                    int delId = sc.nextInt();
                    dao.deleteQuestion(delId);
                    System.out.println("Question Deleted!");
                    break;

                case 4:
                    dao.getAllQuestions().forEach(System.out::println);
                    break;

                case 5:
                    resultDAO.viewAllResults();
                    break;

                case 6:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
