import java.util.List;

public class RandomCategory extends Category {

    public RandomCategory() {
        super("Random");
    }

    @Override
    protected void loadQuestions(List<Question> questions) {
        questions.add(new Question(
                "Planet terbesar di tata surya adalah?",
                List.of("Bumi", "Saturnus", "Jupiter", "Mars"),
                'C'));

        questions.add(new Question(
                "Hewan apa yang dikenal sebagai raja hutan?",
                List.of("Harimau", "Singa", "Serigala", "Cheetah"),
                'B'));

        questions.add(new Question(
                "Benda langit apa yang mengorbit planet?",
                List.of("Asteroid", "Komet", "Bintang", "Satelit"),
                'D'));

        questions.add(new Question(
                "Alat musik yang dimainkan dengan cara digesek adalah?",
                List.of("Suling", "Biola", "Piano", "Gitar"),
                'B'));

        questions.add(new Question(
                "Zat apa yang dibutuhkan manusia untuk bernapas?",
                List.of("Karbon monoksida", "Helium", "Nitrogen murni", "Oksigen"),
                'D'));
    }
}
