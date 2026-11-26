import java.util.ArrayList;

// MODULE 5: HINT MANAGEMENT
public class Module5_Hints {
    private int hintsRemaining = 3;
    private ArrayList<String> hintsUsed = new ArrayList<>();

    public String getHint(String word) {
        if (hintsRemaining == 0) return "No hints remaining!";
        hintsRemaining--;
        hintsUsed.add(word);
        return "Hint: The word starts with '" + word.charAt(0)
                + "' and contains " + word.length() + " letters.";
    }

    public int getHintsRemaining() {
        return hintsRemaining;
    }

    public ArrayList<String> getHintsUsed() {
        return new ArrayList<>(hintsUsed);
    }
}
