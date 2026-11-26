// MODULE 2: WORD SELECTION AND VALIDATION
// Matrix ADT stores the puzzle. Selection checks horizontal,
// vertical and diagonal words in either direction.
public class Module2_Selection {
    private char[][] grid = {
        {'W','O','R','D','A','B','C','D'},
        {'S','E','A','R','C','H','F','G'},
        {'T','A','B','C','D','E','F','H'},
        {'A','B','L','O','V','E','C','I'},
        {'C','D','E','F','G','H','I','J'},
        {'K','P','U','Z','Z','L','E','K'},
        {'A','B','C','D','E','F','G','H'},
        {'E','N','J','O','Y','A','B','C'}
    };

    public char[][] getGrid() {
        return grid;
    }

    public boolean isValidWord(String word) {
        word = word.toUpperCase();
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        if (matches(word, r, c, dr, dc)) return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean matches(String word, int r, int c, int dr, int dc) {
        for (int i = 0; i < word.length(); i++) {
            int nr = r + i * dr;
            int nc = c + i * dc;
            if (nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length)
                return false;
            if (grid[nr][nc] != word.charAt(i)) return false;
        }
        return true;
    }

    public String displayGrid() {
        StringBuilder result = new StringBuilder();
        for (char[] row : grid) {
            for (char ch : row) result.append(ch).append("  ");
            result.append("\n");
        }
        return result.toString();
    }
}
