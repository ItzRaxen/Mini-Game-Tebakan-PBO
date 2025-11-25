import java.util.Collections;
import java.util.List;

public class Question {
    private final String text;
    private final List<String> options;
    private final char correctOption;

    public Question(String text, List<String> options, char correctOption) {
        this.text = text;
        this.options = List.copyOf(options);
        this.correctOption = Character.toUpperCase(correctOption);
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public boolean isCorrect(char choice) {
        return Character.toUpperCase(choice) == correctOption;
    }

    public char getCorrectOption() {
        return correctOption;
    }

    public String getCorrectAnswerText() {
        int index = correctOption - 'A';
        if (index >= 0 && index < options.size()) {
            return options.get(index);
        }
        return "";
    }
}
