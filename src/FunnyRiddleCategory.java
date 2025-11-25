import java.util.List;

public class FunnyRiddleCategory extends Category {

    public FunnyRiddleCategory() {
        super("Tebak Tebakan Lucu");
    }

    @Override
    protected void loadQuestions(List<Question> questions) {
        questions.add(new Question(
                "Orang apa yang kalau ditembak tidak mati?",
                List.of("Orang gak kena", "Orang sakti", "Superman", "Orang pakai rompi"),
                'A'));

        questions.add(new Question(
                "Hewan apa yang namanya cuma terdiri dari dua huruf?",
                List.of("Udang", "Ikan", "Elang", "Hiu"),
                'A'));

        questions.add(new Question(
                "Pintu apa yang walaupun didorong oleh 10 orang tidak akan terbuka?",
                List.of("Pintu akhirat", "Pintu tulisan tarik", "Pintu rahasia", "Pintu hati"),
                'B'));

        questions.add(new Question(
                "Apa bahasa Jepangnya 'Diskon'?",
                List.of("Yamaha-kuran", "Hargana-turuni", "Kurangi-hargana", "Takashimura"),
                'D'));

        questions.add(new Question(
                "Kenapa zombie kalau nyerang selalu bareng-bareng?",
                List.of("Supaya lebih kuat tenaganya", "Karena takut kalo sendirian",
                        "Karena mau reunian sesama zombie", "Karena kalo sendiri itu zomblo"),
                'D'));

        questions.add(new Question(
                "Gajah terbang kelihatan apanya?",
                List.of("Kelihatan angannya", "Kelihatan bohongnya", "Keliatan kakinya", "Keliatan perutnya"),
                'B'));

        questions.add(new Question(
                "Kenapa matahari tenggelam?",
                List.of("Karena bumi berotasi", "Karena ditarik gravitasi", "Karena sudah ngantuk",
                        "Karena gak bisa berenang"),
                'D'));

        questions.add(new Question(
                "Penyanyi luar negeri yang hobi banget naik sepeda?",
                List.of("Ariana Grande", "Ed Seret", "Justin bibir", "Selena Gowes"),
                'D'));

        questions.add(new Question(
                "Apa persamaan jemuran dan telepon?",
                List.of("Sama-sama ditaruh di luar", "Sama-sama punya kabel", "Kalau kring sama-sama diangkat",
                        "Bisa dilipat"),
                'C'));

        questions.add(new Question(
                "Lemari apa yang bisa masuk ke dalam saku celana?",
                List.of("Lemaribu", "Lemari plastik", "Lemari anak", "Lemari es"),
                'A'));
    }
}
