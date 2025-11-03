

import Service.QuizService;
import Service.QuizServiceImpl;
import Util.DBConnection;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuizServiceTest {
    @Test
    void testConnection() {
        assertDoesNotThrow(() -> DBConnection.getConnection());
    }
    @Test
    void testGetAllQuestions() {
        QuizService service = new QuizServiceImpl();
        assertNotNull(service.getAllQuestions());
    }

}
