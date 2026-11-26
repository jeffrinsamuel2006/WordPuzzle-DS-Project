import java.util.ArrayList;

// MODULE 1: WORD LIST MANAGEMENT
// List ADT using a simple ArrayList.
public class Module1_WordList {
    private ArrayList<String> words = new ArrayList<>();
    private ArrayList<String> found = new ArrayList<>();

    public boolean addWord(String word) {
        word = word.toUpperCase();
        if (words.contains(word)) return false;
        words.add(word);
        return true;
    }

    public boolean removeWord(String word) {
        word = word.toUpperCase();
        found.remove(word);
        return words.remove(word);
    }

    public boolean contains(String word) {
        return words.contains(word.toUpperCase());
    }

    public void markFound(String word) {
        word = word.toUpperCase();
        if (words.contains(word) && !found.contains(word)) found.add(word);
    }

    public ArrayList<String> getAllWords() {
        return new ArrayList<>(words);
    }

    public ArrayList<String> getRemainingWords() {
        ArrayList<String> result = new ArrayList<>();
        for (String word : words)
            if (!found.contains(word)) result.add(word);
        return result;
    }

    public ArrayList<String> getFoundWords() {
        return new ArrayList<>(found);
    }
}
