import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Category {
    private final String name;
    private final List<Question> questions = new ArrayList<>();

    protected Category(String name) {
        this.name = name;
        loadQuestions(questions);
    }

    protected abstract void loadQuestions(List<Question> questions);

    public String getName() {
        return name;
    }

    public List<Question> getQuestions() {
        return Collections.unmodifiableList(questions);
    }
}
