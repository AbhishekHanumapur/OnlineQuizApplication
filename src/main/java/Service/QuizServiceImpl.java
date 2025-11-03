package Service;

import DAO.QuizDAO;
import DAO.QuizDAOImpl;
import DAO.QuizResultDAO;
import DAO.QuizResultDAOImpl;
import Model.Questions;
import Exception.InvalidInputException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

public class QuizServiceImpl implements QuizService {
    private QuizDAO dao = new QuizDAOImpl();
    private QuizResultDAO resultDAO = new QuizResultDAOImpl();
    private static final Logger logger = LoggerFactory.getLogger(QuizServiceImpl.class);

    @Override
    public List<Questions> getAllQuestions() {
        return dao.getAllQuestions();
    }

    @Override
    public void startQuiz() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();
        System.out.print("Enter your Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Would you like to start the quiz? (yes/no): ");
        String choice = sc.nextLine().trim().toLowerCase();

        if (!choice.equals("yes")) {
            System.out.println(" Thanks " + name + "! Exiting quiz.");
            return;
        }

        int userId = resultDAO.saveUser(name, age);
        List<Questions> questions = dao.getAllQuestions();
        int score = 0;

        for (Questions q : questions) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("A) " + q.getOptionA());
            System.out.println("B) " + q.getOptionB());
            System.out.println("C) " + q.getOptionC());
            System.out.println("D) " + q.getOptionD());

            char ans = ' ';
            boolean valid = false;

            while (!valid) {
                System.out.print("Enter your answer: ");
                String input = sc.next().trim().toUpperCase();

                try {
                    if (!input.matches("[ABCD]")) {
                        throw new InvalidInputException(" Invalid input! Please enter A, B, C, or D only.");
                    }
                    ans = input.charAt(0);
                    valid = true; // exit loop when input is valid
                } catch (InvalidInputException e) {
                    System.out.println(e.getMessage());
                    logger.warn("User entered invalid option: {}", input);
                }
            }

            if (ans == q.getCorrectOption()) score++;
        }

        System.out.println("\n " + name + ", your score: " + score + "/" + questions.size());
        resultDAO.saveResult(userId, score, questions.size());
    }
}
