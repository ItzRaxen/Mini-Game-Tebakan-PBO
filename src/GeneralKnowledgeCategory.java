import java.util.List;

public class GeneralKnowledgeCategory extends Category {

    public GeneralKnowledgeCategory() {
        super("Pengetahuan Umum");
    }

    @Override
    protected void loadQuestions(List<Question> questions) {
        questions.add(new Question(
                "Berapakah jumlah provinsi di Indonesia saat ini (per tahun 2024)?",
                List.of("38 provinsi", "37 provinsi", "33 provinsi", "34 provinsi"),
                'A'));

        questions.add(new Question(
                "Sungai manakah yang dinobatkan sebagai sungai terpanjang di dunia?",
                List.of("Sungai Yangtze", "Sungai Amazon", "Sungai Mississippi", "Sungai Nil"),
                'D'));

        questions.add(new Question(
                "Planet manakah yang dikenal sebagai 'Planet Merah'?",
                List.of("Venus", "Jupiter", "Mars", "Saturnus"),
                'C'));

        questions.add(new Question(
                "Apakah ibukota dari negara Turki?",
                List.of("Ankara", "Istanbul", "Bursa", "Antalya"),
                'A'));

        questions.add(new Question(
                "Binatang apa yang disebut sebagai mamalia terbesar di dunia?",
                List.of("Jerapah", "Gajah Afrika", "Paus Biru", "Hiu Paus"),
                'C'));

        questions.add(new Question(
                "Kerajaan Hindu tertua di Indonesia adalah?",
                List.of("Kerajaan Sriwijaya", "Kerajaan Majapahit", "Kerajaan Tarumanegara", "Kerajaan Kutai"),
                'D'));

        questions.add(new Question(
                "Mata uang resmi negara Jepang adalah?",
                List.of("Baht", "Yuan", "Won", "Yen"),
                'D'));

        questions.add(new Question(
                "Siapakah tokoh yang dikenal sebagai penemu World Wide Web (WWW)?",
                List.of("Steve Jobs", "Tim Berners-Lee", "Bill Gates", "Mark Zuckerberg"),
                'B'));

        questions.add(new Question(
                "Bintang terdekat dengan Tata Surya kita adalah",
                List.of("Sirius", "Andromeda", "Betelgeuse", "Proxima Centauri"),
                'D'));

        questions.add(new Question(
                "Peristiwa jatuhnya kota Konstantinopel ke tangan Turki Utsmani yang menandai berakhirnya Abad Pertengahan terjadi pada tahun",
                List.of("1534", "1453", "1542", "1452"),
                'B'));
    }
}
