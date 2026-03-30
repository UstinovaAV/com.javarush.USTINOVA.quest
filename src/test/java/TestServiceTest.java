import com.javarush.USTINOVA.quest.service.TestService;
import com.javarush.USTINOVA.quest.model.Question;
import com.javarush.USTINOVA.quest.model.Answer;
import org.junit.jupiter.api.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestServiceTest {

    private TestService testService;

    @BeforeEach
    public void setUp() {
        testService = new TestService();
    }

    @Test
    public void testGetQuestion1() {
        Question question = testService.getQuestion(1);
        assertNotNull(question);
        assertEquals(1, question.getId());
        assertTrue(question.getText().contains("лицо") || question.getText().contains("мозги"));
    }

    @Test
    public void testGetQuestion2() {
        Question question = testService.getQuestion(2);
        assertNotNull(question);
        assertEquals(2, question.getId());
    }

    @Test
    public void testGetAnswersForQuestion1() {
        List<Answer> answers = testService.getAnswers(1);
        assertNotNull(answers);
        assertEquals(2, answers.size());
    }

    @Test
    public void testGetAnswersForFrontendPath() {
        List<Answer> answers = testService.getAnswersForPath("frontend");
        assertNotNull(answers);
        assertEquals(2, answers.size());
    }

    @Test
    public void testGetAnswersForBackendPath() {
        List<Answer> answers = testService.getAnswersForPath("backend");
        assertNotNull(answers);
        assertEquals(2, answers.size());
    }

    @Test
    public void testGetResultFrontend() {
        String result = testService.getResult(21, "frontend");
        assertEquals("UI Developer", result);
    }

    @Test
    public void testGetResultBackend() {
        String result = testService.getResult(21, "backend");
        assertEquals("API Developer", result);
    }
}
