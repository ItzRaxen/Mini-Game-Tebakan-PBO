import java.util.List;

public class SocialCategory extends Category {

    public SocialCategory() {
        super("Ilmu Sosial");
    }

    @Override
    protected void loadQuestions(List<Question> questions) {
        questions.add(new Question(
                "Apa ibu kota Indonesia?",
                List.of("Jakarta", "Bandung", "Surabaya", "Medan"),
                'A'));

        questions.add(new Question(
                "Sistem pemerintahan apa yang dianut Indonesia?",
                List.of("Monarki", "Republik", "Kesultanan", "Federasi"),
                'B'));

        questions.add(new Question(
                "Lembaga yang berperan membuat undang-undang nasional adalah?",
                List.of("MA", "BPK", "DPR", "KPU"),
                'C'));

        questions.add(new Question(
                "Tokoh yang memproklamasikan kemerdekaan Indonesia adalah?",
                List.of("Soedirman dan Gatot Subroto", "Soekarno dan Mohammad Hatta",
                        "Ki Hajar Dewantara dan Tan Malaka", "Mohammad Natsir dan Sjahrir"),
                'B'));

        questions.add(new Question(
                "Apa mata uang resmi Republik Indonesia?",
                List.of("Ringgit", "Dollar", "Rupiah", "Baht"),
                'C'));
    }
}
