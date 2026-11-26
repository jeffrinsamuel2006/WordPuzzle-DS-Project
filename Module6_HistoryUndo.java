import java.util.Stack;

// MODULE 6: MOVE HISTORY AND UNDO
// Stack follows LIFO: the latest successful move is undone first.
public class Module6_HistoryUndo {
    private Stack<String> history = new Stack<>();

    public void record(String word) {
        history.push(word);
    }

    public String undo() {
        if (history.empty()) return null;
        return history.pop();
    }

    public Stack<String> getHistory() {
        return (Stack<String>) history.clone();
    }

    public boolean canUndo() {
        return !history.empty();
    }
}
