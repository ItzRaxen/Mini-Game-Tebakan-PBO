import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> startGame();
                case "2" -> {
                    System.out.println("Terima kasih sudah bermain. Sampai jumpa!");
                    running = false;
                }
                default -> System.out.println("Pilihan tidak dikenal. Coba lagi.\n");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("==============================");
        System.out.println("Selamat Datang di Game Tebak Tebakan");
        System.out.println("==============================");
        System.out.println("[1] Start Game");
        System.out.println("[2] Exit");
        System.out.print("Pilih menu: ");
    }

    private void startGame() {
        Category category = chooseCategory();
        if (category == null) {
            System.out.println("Batal memulai game. Kembali ke menu utama.\n");
            return;
        }

        Player player = new Player(3);
        Game game = new Game(player, category, scanner);
        game.play();
        System.out.println("\nKembali ke menu utama...\n");
    }

    private Category chooseCategory() {
        while (true) {
            printCategoryMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return new SocialCategory();
                case "2":
                    return new SportsCategory();
                case "3":
                    return new RandomCategory();
                case "4":
                    return new GeneralKnowledgeCategory();
                case "5":
                    return new FunnyRiddleCategory();
                case "0":
                    return null;
                default:
                    System.out.println("Pilihan kategori tidak valid. Coba lagi.\n");
            }
        }
    }

    private void printCategoryMenu() {
        System.out.println("\n=== Pilih Kategori ===");
        System.out.println("[1] Ilmu Sosial");
        System.out.println("[2] Olahraga (Bola)");
        System.out.println("[3] Random");
        System.out.println("[4] Pengetahuan Umum");
        System.out.println("[5] Tebak Tebakan Lucu");
        System.out.println("[0] Batal");
        System.out.print("Pilih kategori: ");
    }
}
