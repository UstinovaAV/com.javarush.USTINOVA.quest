import com.javarush.USTINOVA.quest.repository.GameRepository;
import com.javarush.USTINOVA.quest.model.Question;
import com.javarush.USTINOVA.quest.model.Answer;
import org.junit.jupiter.api.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameRepositoryTest {

    private GameRepository repository;

    @BeforeEach
    public void setUp() {
        repository = new GameRepository();
    }

    @Test
    public void testGetQuestion1() {
        Question question = repository.getQuestion(1);
        assertNotNull(question);
        assertEquals(1, question.getId());
    }

    @Test
    public void testGetQuestion2() {
        Question question = repository.getQuestion(2);
        assertNotNull(question);
        assertEquals(2, question.getId());
    }

    @Test
    public void testGetAnswers() {
        List<Answer> answers = repository.getAnswers(1);
        assertNotNull(answers);
        assertEquals(2, answers.size());
    }

    @Test
    public void testGetAnswersForPath() {
        List<Answer> frontendAnswers = repository.getAnswersForPath("frontend");
        List<Answer> backendAnswers = repository.getAnswersForPath("backend");

        assertNotNull(frontendAnswers);
        assertNotNull(backendAnswers);
        assertEquals(2, frontendAnswers.size());
        assertEquals(2, backendAnswers.size());
    }
}