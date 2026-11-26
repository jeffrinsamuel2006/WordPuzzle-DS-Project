import java.util.LinkedList;

// MODULE 4: PLAYER TURN MANAGEMENT
// Queue behaviour: first player to join gets the first turn.
// After a turn, the player moves to the back (circular queue).
public class Module4_PlayerTurns {
    private LinkedList<String> players = new LinkedList<>();

    public void addPlayer(String name) {
        if (!players.contains(name)) players.addLast(name);
    }

    public String currentPlayer() {
        return players.isEmpty() ? "No player" : players.getFirst();
    }

    public void nextTurn() {
        if (!players.isEmpty()) {
            String player = players.removeFirst();
            players.addLast(player);
        }
    }

    public LinkedList<String> getPlayers() {
        return new LinkedList<>(players);
    }

    public void removePlayer(String name) {
        players.remove(name);
    }
}
