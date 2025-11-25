public class Player {
    private int lives;
    private int score;

    public Player(int initialLives) {
        this.lives = initialLives;
        this.score = 0;
    }

    public int getLives() {
        return lives;
    }

    public int getScore() {
        return score;
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public void addScore(int points) {
        if (points > 0) {
            score += points;
        }
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }
}
