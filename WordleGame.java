public class WordleGame {
    private int Guesses;
    private String secret;
    private boolean solved;

    public WordleGame(String secret) {
        this.Guesses = 6;
        this.secret = secret;
        this.solved = false;
    }

    public int getGuessesLeft() {
        return Guesses;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean isOver() {
        if (Guesses == 0 || isSolved())
            return true;
        else
            return false;
    }

    public String guess(String word) {
        String check = "";

        if (!isOver()) {
            for (int i = 0; i < word.length(); i++) {
                check+=check(word,i);
            }
            if (check.equals("GGGGG"))solved = true;
            Guesses--;
            return check;
        } else
            return "GAME OVER";
    }

    public String check(String word,int i) {
        for (int f = 0; f < word.length(); f++) {
            if (word.charAt(i) == secret.charAt(f) 
            && word.charAt(i) != secret.charAt(i))return "Y";
            if (word.charAt(i) == secret.charAt(i))return "G";
        }
        return "-";
    }
}
