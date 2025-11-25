import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Game {
    private final Player player;
    private final Category category;
    private final Scanner scanner;

    public Game(Player player, Category category, Scanner scanner) {
        this.player = player;
        this.category = category;
        this.scanner = scanner;
    }

    public void play() {
        System.out.println("\nMemulai permainan kategori: " + category.getName());
        List<Question> questions = category.getQuestions();
        int number = 1;
        boolean lifeDepleted = false;

        for (Question question : questions) {
            presentQuestion(question, number++);
            char answer = askForAnswer();
            if (question.isCorrect(answer)) {
                player.addScore(10);
                System.out.println("Benar! Skor kamu sekarang: " + player.getScore());
            } else {
                player.loseLife();
                System.out.println("Salah! Nyawa tersisa: " + player.getLives());
                if (!player.isAlive()) {
                    lifeDepleted = true;
                    break;
                }
            }
        }

        if (lifeDepleted) {
            System.out.println("\nGame Over. Nyawa habis.");
        } else {
            System.out.println("\nSelamat! Kamu berhasil menyelesaikan kategori " + category.getName() + ".");
        }
        System.out.println("Total skor: " + player.getScore());
    }

    private void presentQuestion(Question question, int number) {
        System.out.println("\nPertanyaan " + number + ": " + question.getText());
        List<String> options = question.getOptions();
        for (int i = 0; i < options.size(); i++) {
            char label = (char) ('A' + i);
            System.out.println(label + ". " + options.get(i));
        }
    }

    private char askForAnswer() {
        while (true) {
            System.out.print("Jawabanmu (A/B/C/D): ");
            String input = scanner.nextLine().trim().toUpperCase(Locale.ROOT);
            if (input.length() == 1) {
                char choice = input.charAt(0);
                if (choice >= 'A' && choice <= 'D') {
                    return choice;
                }
            }
            System.out.println("Input tidak valid. Masukkan huruf A sampai D.");
        }
    }
}
