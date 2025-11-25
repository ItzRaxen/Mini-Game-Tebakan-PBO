import java.util.List;

public class SportsCategory extends Category {

    public SportsCategory() {
        super("Olahraga (Bola)");
    }

    @Override
    protected void loadQuestions(List<Question> questions) {
        questions.add(new Question(
                "Berapa jumlah pemain inti dalam satu tim sepak bola saat pertandingan dimulai?",
                List.of("9 pemain", "10 pemain", "11 pemain", "12 pemain"),
                'C'));

        questions.add(new Question(
                "Negara mana yang memenangkan Piala Dunia FIFA 2018?",
                List.of("Jerman", "Brasil", "Prancis", "Kroasia"),
                'C'));

        questions.add(new Question(
                "Klub mana yang dijuluki \"Setan Merah\"?",
                List.of("Manchester United", "AC Milan", "Bayern Munich", "Liverpool"),
                'A'));

        questions.add(new Question(
                "Siapakah pesepak bola yang dijuluki La Pulga?",
                List.of("Lionel Messi", "Cristiano Ronaldo", "Neymar Jr", "Kylian Mbappe"),
                'A'));

        questions.add(new Question(
                "Apa nama trofi tertinggi untuk kompetisi klub Eropa?",
                List.of("Copa America", "UEFA Champions League", "Europa League", "Piala Sudamericana"),
                'B'));
    }
}
