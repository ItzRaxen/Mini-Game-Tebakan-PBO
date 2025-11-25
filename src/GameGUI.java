import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class GameGUI extends JFrame {

    private static final Color BACKGROUND_COLOR = new Color(13, 20, 35);
    private static final Color CARD_COLOR = new Color(32, 44, 70);
    private static final Color PRIMARY_COLOR = new Color(10, 196, 186);
    private static final Color SECONDARY_COLOR = new Color(92, 107, 153);
    private static final Color ANSWER_COLOR = new Color(50, 63, 95);
    private static final Color POSITIVE_COLOR = new Color(129, 199, 132);
    private static final Color NEGATIVE_COLOR = new Color(239, 83, 80);

    private static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 26);
    private static final Font SUBTITLE_FONT = new Font("SansSerif", Font.PLAIN, 16);
    private static final Font QUESTION_FONT = new Font("SansSerif", Font.BOLD, 18);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 16);

    private static final String CARD_MAIN = "MAIN";
    private static final String CARD_CATEGORY = "CATEGORY";
    private static final String CARD_QUESTION = "QUESTION";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);

    private Category selectedCategory;
    private Player player;

    private JPanel mainPanel;
    private JPanel categoryPanel;
    private JPanel questionPanel;

    private JButton btnStart;
    private JButton btnExit;
    private JButton btnSosial, btnOlahraga, btnRandom, btnPengetahuan, btnLucu;

    private JTextArea questionTextArea;
    private JButton btnA, btnB, btnC, btnD;
    private JLabel labelLives, labelScore, progressLabel, feedbackLabel;

    private int currentIndex = 0;
    private List<Question> activeQuestions;

    public GameGUI() {
        setTitle("Game Tebak Tebakan");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        cardPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        cardPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(cardPanel);

        initMainMenu();
        initCategoryMenu();
        initQuestionUI();
        showMainMenu();

        setVisible(true);
    }

    private void initMainMenu() {
        mainPanel = createCardPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Selamat Datang di Game Tebak Tebakan");
        title.setFont(TITLE_FONT);
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Uji pengetahuan dan humor kamu dalam berbagai kategori seru!");
        subtitle.setFont(SUBTITLE_FONT);
        subtitle.setForeground(new Color(200, 205, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnStart = createPrimaryButton("Mulai Permainan");
        btnStart.addActionListener(e -> showCategoryMenu());

        btnExit = createSecondaryButton("Keluar");
        btnExit.addActionListener(e -> System.exit(0));

        mainPanel.add(Box.createVerticalGlue());
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(btnStart);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(btnExit);
        mainPanel.add(Box.createVerticalGlue());

        cardPanel.add(mainPanel, CARD_MAIN);
    }

    private void initCategoryMenu() {
        categoryPanel = createCardPanel();
        categoryPanel.setLayout(new BoxLayout(categoryPanel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Pilih Kategori Soal");
        label.setFont(TITLE_FONT.deriveFont(22f));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel("Setiap kategori memberikan pengalaman berbeda. Pilih favoritmu!");
        description.setFont(SUBTITLE_FONT);
        description.setForeground(new Color(200, 205, 220));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnSosial = createPrimaryButton("Ilmu Sosial");
        btnOlahraga = createPrimaryButton("Olahraga (Bola)");
        btnRandom = createPrimaryButton("Random");
        btnPengetahuan = createPrimaryButton("Pengetahuan Umum");
        btnLucu = createPrimaryButton("Tebak Tebakan Lucu");

        btnSosial.addActionListener(e -> startCategory(new SocialCategory()));
        btnOlahraga.addActionListener(e -> startCategory(new SportsCategory()));
        btnRandom.addActionListener(e -> startCategory(new RandomCategory()));
        btnPengetahuan.addActionListener(e -> startCategory(new GeneralKnowledgeCategory()));
        btnLucu.addActionListener(e -> startCategory(new FunnyRiddleCategory()));

        JButton btnBack = createSecondaryButton("Kembali ke Menu Utama");
        btnBack.addActionListener(e -> showMainMenu());

        categoryPanel.add(Box.createVerticalGlue());
        categoryPanel.add(label);
        categoryPanel.add(Box.createVerticalStrut(8));
        categoryPanel.add(description);
        categoryPanel.add(Box.createVerticalStrut(20));
        categoryPanel.add(btnSosial);
        categoryPanel.add(Box.createVerticalStrut(10));
        categoryPanel.add(btnOlahraga);
        categoryPanel.add(Box.createVerticalStrut(10));
        categoryPanel.add(btnRandom);
        categoryPanel.add(Box.createVerticalStrut(10));
        categoryPanel.add(btnPengetahuan);
        categoryPanel.add(Box.createVerticalStrut(10));
        categoryPanel.add(btnLucu);
        categoryPanel.add(Box.createVerticalStrut(20));
        categoryPanel.add(btnBack);
        categoryPanel.add(Box.createVerticalGlue());

        cardPanel.add(categoryPanel, CARD_CATEGORY);
    }

    private void initQuestionUI() {
        questionPanel = createCardPanel();
        questionPanel.setLayout(new BorderLayout(0, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        progressLabel = createInfoLabel("Pertanyaan 0/0");
        topPanel.add(progressLabel, BorderLayout.WEST);

        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        statsPanel.setOpaque(false);
        labelLives = createInfoLabel("Nyawa: -");
        labelScore = createInfoLabel("Skor: -");
        statsPanel.add(labelLives);
        statsPanel.add(labelScore);
        topPanel.add(statsPanel, BorderLayout.EAST);

        questionPanel.add(topPanel, BorderLayout.NORTH);

        questionTextArea = new JTextArea();
        questionTextArea.setFont(QUESTION_FONT);
        questionTextArea.setForeground(Color.WHITE);
        questionTextArea.setOpaque(false);
        questionTextArea.setEditable(false);
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setBorder(new EmptyBorder(10, 0, 10, 0));

        JScrollPane scrollPane = new JScrollPane(questionTextArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        questionPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel answerPanel = new JPanel(new BorderLayout(0, 10));
        answerPanel.setOpaque(false);

        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 15, 15));
        buttonGrid.setOpaque(false);
        btnA = createAnswerButton();
        btnB = createAnswerButton();
        btnC = createAnswerButton();
        btnD = createAnswerButton();

        btnA.addActionListener(e -> answer('A'));
        btnB.addActionListener(e -> answer('B'));
        btnC.addActionListener(e -> answer('C'));
        btnD.addActionListener(e -> answer('D'));

        buttonGrid.add(btnA);
        buttonGrid.add(btnB);
        buttonGrid.add(btnC);
        buttonGrid.add(btnD);

        answerPanel.add(buttonGrid, BorderLayout.CENTER);

        feedbackLabel = createInfoLabel(" ");
        feedbackLabel.setForeground(POSITIVE_COLOR);

        JButton btnChangeCategory = createSecondaryButton("Ganti Kategori");
        btnChangeCategory.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Keluar dari kategori ini dan kembali ke daftar kategori?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                showCategoryMenu();
            }
        });

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(feedbackLabel, BorderLayout.CENTER);
        footer.add(btnChangeCategory, BorderLayout.EAST);

        answerPanel.add(footer, BorderLayout.SOUTH);

        questionPanel.add(answerPanel, BorderLayout.SOUTH);

        cardPanel.add(questionPanel, CARD_QUESTION);
    }

    private void startCategory(Category category) {
        this.selectedCategory = category;
        this.activeQuestions = category.getQuestions();
        this.player = new Player(3);
        this.currentIndex = 0;

        showQuestionScreen();
        loadQuestion();
    }

    private void loadQuestion() {
        Question question = activeQuestions.get(currentIndex);
        questionTextArea.setText(question.getText());

        List<String> options = question.getOptions();
        btnA.setText("A. " + options.get(0));
        btnB.setText("B. " + options.get(1));
        btnC.setText("C. " + options.get(2));
        btnD.setText("D. " + options.get(3));

        feedbackLabel.setText(" ");
        feedbackLabel.setForeground(POSITIVE_COLOR);

        updateStatus();
    }

    private void answer(char choice) {
        Question question = activeQuestions.get(currentIndex);

        if (question.isCorrect(choice)) {
            player.addScore(10);
            feedbackLabel.setText("Jawaban benar! +10 poin");
            feedbackLabel.setForeground(POSITIVE_COLOR);
        } else {
            player.loseLife();
            feedbackLabel.setText("Kurang tepat. Jawaban benar: " + question.getCorrectOption()
                    + " (" + question.getCorrectAnswerText() + ")");
            feedbackLabel.setForeground(NEGATIVE_COLOR);
        }

        updateStatus();

        if (player.getLives() <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Nyawa habis! Skor akhir: " + player.getScore(),
                    "Game Over", JOptionPane.INFORMATION_MESSAGE);
            showMainMenu();
            return;
        }

        currentIndex++;
        if (currentIndex >= activeQuestions.size()) {
            JOptionPane.showMessageDialog(this,
                    "Selamat! Kamu menuntaskan kategori " + selectedCategory.getName()
                            + ".\nSkor akhir: " + player.getScore(),
                    "Selesai", JOptionPane.INFORMATION_MESSAGE);
            showMainMenu();
            return;
        }

        loadQuestion();
    }

    private void updateStatus() {
        if (player == null) {
            labelLives.setText("Nyawa: -");
            labelScore.setText("Skor: -");
            progressLabel.setText("Pertanyaan 0/0");
            return;
        }

        labelLives.setText("Nyawa: " + player.getLives());
        labelScore.setText("Skor: " + player.getScore());
        progressLabel.setText("Pertanyaan " + (currentIndex + 1) + "/" + activeQuestions.size());
    }

    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_COLOR);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));
        return panel;
    }

    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SUBTITLE_FONT);
        label.setForeground(Color.WHITE);
        return label;
    }

    private JButton createPrimaryButton(String text) {
        JButton button = baseMenuButton(text);
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.BLACK);
        return button;
    }

    private JButton createSecondaryButton(String text) {
        JButton button = baseMenuButton(text);
        button.setBackground(SECONDARY_COLOR);
        button.setForeground(Color.WHITE);
        return button;
    }

    private JButton baseMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 18, 12, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        return button;
    }

    private JButton createAnswerButton() {
        JButton button = new JButton();
        button.setFont(BUTTON_FONT);
        button.setBackground(ANSWER_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(12, 16, 12, 16));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        return button;
    }

    private void showMainMenu() {
        cardLayout.show(cardPanel, CARD_MAIN);
    }

    private void showCategoryMenu() {
        cardLayout.show(cardPanel, CARD_CATEGORY);
    }

    private void showQuestionScreen() {
        cardLayout.show(cardPanel, CARD_QUESTION);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameGUI::new);
    }
}
