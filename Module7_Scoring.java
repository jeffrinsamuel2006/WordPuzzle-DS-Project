import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

// MODULE 7: SCORE AND RANKING
// HashMap stores player scores; sorting displays the ranking.
public class Module7_Scoring {
    private HashMap<String, Integer> scores = new HashMap<>();

    public void addPlayer(String name) {
        scores.putIfAbsent(name, 0);
    }

    public void addPoints(String name, int points) {
        scores.put(name, scores.getOrDefault(name, 0) + points);
    }

    public void deductPoints(String name, int points) {
        scores.put(name, Math.max(0, scores.getOrDefault(name, 0) - points));
    }

    public int getScore(String name) {
        return scores.getOrDefault(name, 0);
    }

    public String leaderboard() {
        ArrayList<String> names = new ArrayList<>(scores.keySet());
        names.sort((a, b) -> scores.get(b) - scores.get(a));
        StringBuilder result = new StringBuilder("LEADERBOARD\n");
        for (int i = 0; i < names.size(); i++)
            result.append(i + 1).append(". ").append(names.get(i))
                  .append(" - ").append(scores.get(names.get(i))).append(" points\n");
        return result.toString();
    }
}
