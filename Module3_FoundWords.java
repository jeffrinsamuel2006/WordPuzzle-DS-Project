import java.util.LinkedList;

// MODULE 3: FOUND WORD TRACKING
// LinkedList stores words in the order they are discovered.
public class Module3_FoundWords {
    private LinkedList<String> foundWords = new LinkedList<>();

    public boolean addFoundWord(String word) {
        word = word.toUpperCase();
        if (foundWords.contains(word)) return false;
        foundWords.add(word);
        return true;
    }

    public boolean hasFound(String word) {
        return foundWords.contains(word.toUpperCase());
    }

    public LinkedList<String> getFoundWords() {
        return new LinkedList<>(foundWords);
    }

    public int count() {
        return foundWords.size();
    }
}
