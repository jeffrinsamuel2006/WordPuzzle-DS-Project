import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// MODULE 8: GAME COMPLETION AND STATISTICS
// Main GUI integrating Modules 1-7.
public class Module8_CompletionStatistics extends JFrame {
    private final Module1_WordList wordList = new Module1_WordList();
    private final Module2_Selection puzzle = new Module2_Selection();
    private final Module3_FoundWords found = new Module3_FoundWords();
    private final Module4_PlayerTurns turns = new Module4_PlayerTurns();
    private final Module5_Hints hints = new Module5_Hints();
    private final Module6_HistoryUndo history = new Module6_HistoryUndo();
    private final Module7_Scoring scores = new Module7_Scoring();

    private final JPanel gridPanel = new JPanel(new GridLayout(8, 8, 5, 5));
    private final JLabel[][] gridCells = new JLabel[8][8];
    private int startRow = -1, startCol = -1;
    private boolean selectingEnd = false;
    private final JTextArea infoArea = new JTextArea();
    private final JTextField answerField = new JTextField(14);
    private final JLabel playerLabel = new JLabel();
    private final JLabel statusLabel = new JLabel(" Find a hidden word and enter it below.");

    private final Color navy = new Color(22, 37, 62);
    private final Color blue = new Color(49, 105, 180);
    private final Color background = new Color(241, 245, 250);
    private final Color muted = new Color(105, 119, 139);

    public Module8_CompletionStatistics() {
        setTitle("Word Puzzle | Data Structures Project");
        setSize(1000, 700);
        setMinimumSize(new Dimension(850, 620));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(background);
        setLayout(new BorderLayout());

        for (String word : new String[]{"WORD", "SEARCH", "LOVE", "PUZZLE", "ENJOY"})
            wordList.addWord(word);

        turns.addPlayer("Player 1");
        turns.addPlayer("Player 2");
        scores.addPlayer("Player 1");
        scores.addPlayer("Player 2");

        add(buildHeader(), BorderLayout.NORTH);
        add(buildContent(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
        refresh();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(19, 25, 19, 25));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("WORD PUZZLE");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 27));

        JLabel subtitle = new JLabel("A MULTIPLAYER WORD SEARCH GAME");
        subtitle.setForeground(new Color(190, 205, 225));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));

        titles.add(title);
        titles.add(Box.createVerticalStrut(3));
        titles.add(subtitle);
        header.add(titles, BorderLayout.WEST);

        JLabel tag = new JLabel("DATA STRUCTURES PROJECT");
        tag.setForeground(new Color(220, 232, 248));
        tag.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.add(tag, BorderLayout.EAST);
        return header;
    }

    private JPanel buildContent() {
        JPanel content = new JPanel(new BorderLayout(18, 14));
        content.setBackground(background);
        content.setBorder(new EmptyBorder(20, 22, 17, 22));

        JPanel left = new JPanel(new BorderLayout(10, 12));
        left.setOpaque(false);

        JPanel intro = new JPanel();
        intro.setOpaque(false);
        intro.setLayout(new BoxLayout(intro, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Find the hidden words");
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setForeground(navy);

        JLabel description = new JLabel("Search the letter grid, then submit the word you discover.");
        description.setFont(new Font("SansSerif", Font.PLAIN, 12));
        description.setForeground(muted);

        intro.add(heading);
        intro.add(Box.createVerticalStrut(4));
        intro.add(description);
        left.add(intro, BorderLayout.NORTH);

        gridPanel.setBackground(Color.WHITE);
        gridPanel.setBorder(new EmptyBorder(13, 13, 13, 13));
        gridPanel.setPreferredSize(new Dimension(430, 430));
        buildLetterGrid();
        JPanel gridCard = card(gridPanel);
        left.add(gridCard, BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(300, 430));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JPanel turnCard = new JPanel(new BorderLayout(5, 7));
        turnCard.setBackground(navy);
        turnCard.setBorder(new EmptyBorder(15, 17, 15, 17));
        JLabel turnTitle = new JLabel("CURRENT TURN");
        turnTitle.setForeground(new Color(190, 205, 225));
        turnTitle.setFont(new Font("SansSerif", Font.BOLD, 10));
        playerLabel.setForeground(Color.WHITE);
        playerLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        turnCard.add(turnTitle, BorderLayout.NORTH);
        turnCard.add(playerLabel, BorderLayout.CENTER);
        right.add(turnCard);
        right.add(Box.createVerticalStrut(13));

        JPanel wordsCard = new JPanel(new BorderLayout(8, 8));
        wordsCard.setBackground(Color.WHITE);
        wordsCard.setBorder(new EmptyBorder(14, 15, 14, 15));
        JLabel wordsTitle = new JLabel("WORD CHECKLIST");
        wordsTitle.setForeground(navy);
        wordsTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        wordsCard.add(wordsTitle, BorderLayout.NORTH);

        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        infoArea.setForeground(new Color(48, 61, 80));
        infoArea.setBackground(Color.WHITE);
        infoArea.setBorder(null);
        wordsCard.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        right.add(wordsCard);
        right.add(Box.createVerticalStrut(13));

        JPanel scoreCard = new JPanel(new BorderLayout(5, 5));
        scoreCard.setBackground(Color.WHITE);
        scoreCard.setBorder(new EmptyBorder(13, 15, 13, 15));
        JLabel scoreTitle = new JLabel("GAME CONTROLS");
        scoreTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        scoreTitle.setForeground(navy);
        JLabel scoreText = new JLabel("Hints: 3 available at the start");
        scoreText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        scoreText.setForeground(muted);
        scoreCard.add(scoreTitle, BorderLayout.NORTH);
        scoreCard.add(scoreText, BorderLayout.CENTER);
        right.add(scoreCard);

        content.add(left, BorderLayout.CENTER);
        content.add(right, BorderLayout.EAST);
        return content;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout(10, 8));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(12, 22, 12, 22));

        JPanel input = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        input.setOpaque(false);
        JLabel enter = new JLabel("Your word");
        enter.setFont(new Font("SansSerif", Font.BOLD, 12));
        answerField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        answerField.setPreferredSize(new Dimension(155, 34));
        input.add(enter);
        input.add(answerField);

        JButton submit = makeButton("Submit word", blue);
        submit.addActionListener(e -> submitWord());
        JButton hint = makeButton("Get hint", new Color(15, 139, 115));
        hint.addActionListener(e -> showHint());
        JButton undo = makeButton("Undo", new Color(100, 116, 139));
        undo.addActionListener(e -> undoMove());
        JButton stats = makeButton("Statistics", navy);
        stats.addActionListener(e -> showStatistics());

        input.add(submit);
        input.add(hint);
        input.add(undo);
        input.add(stats);
        footer.add(input, BorderLayout.CENTER);

        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        statusLabel.setForeground(muted);
        footer.add(statusLabel, BorderLayout.SOUTH);
        return footer;
    }

    private JPanel card(JComponent component) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 229, 238)),
                new EmptyBorder(4, 4, 4, 4)));
        panel.add(component);
        return panel;
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                new EmptyBorder(9, 13, 9, 13)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void buildLetterGrid() {
        gridPanel.removeAll();
        char[][] letters = puzzle.getGrid();
        for (int r = 0; r < letters.length; r++) {
            for (int c = 0; c < letters[r].length; c++) {
                final int row = r, col = c;
                JLabel cell = new JLabel(String.valueOf(letters[r][c]), SwingConstants.CENTER);
                cell.setOpaque(true);
                cell.setBackground(new Color(239, 245, 253));
                cell.setForeground(navy);
                cell.setFont(new Font("SansSerif", Font.BOLD, 17));
                cell.setBorder(BorderFactory.createLineBorder(new Color(218, 228, 241)));
                cell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                cell.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent e) {
                        selectGridCell(row, col);
                    }
                });
                gridCells[r][c] = cell;
                gridPanel.add(cell);
            }
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }


    // Click the first letter and then the last letter to select a word.
    private void selectGridCell(int row, int col) {
        if (!selectingEnd) {
            startRow = row;
            startCol = col;
            selectingEnd = true;
            clearGridSelection();
            gridCells[row][col].setBackground(new Color(255, 218, 120));
            statusLabel.setText(" First letter selected. Now click the last letter.");
            return;
        }

        int rowDiff = row - startRow;
        int colDiff = col - startCol;
        int rowStep = Integer.compare(rowDiff, 0);
        int colStep = Integer.compare(colDiff, 0);

        if (rowDiff != 0 && colDiff != 0 && Math.abs(rowDiff) != Math.abs(colDiff)) {
            statusLabel.setText(" Select a straight horizontal, vertical, or diagonal word.");
            selectingEnd = false;
            clearGridSelection();
            return;
        }

        StringBuilder selected = new StringBuilder();
        int steps = Math.max(Math.abs(rowDiff), Math.abs(colDiff));
        for (int i = 0; i <= steps; i++) {
            int r = startRow + i * rowStep;
            int c = startCol + i * colStep;
            selected.append(puzzle.getGrid()[r][c]);
            gridCells[r][c].setBackground(new Color(183, 225, 255));
        }
        gridCells[startRow][startCol].setBackground(new Color(255, 218, 120));
        gridCells[row][col].setBackground(new Color(130, 205, 160));

        String chosenWord = selected.toString();
        if (!wordList.contains(chosenWord) && wordList.contains(new StringBuilder(chosenWord).reverse().toString())) {
            chosenWord = new StringBuilder(chosenWord).reverse().toString();
        }
        answerField.setText(chosenWord);
        statusLabel.setText(" Selected: " + chosenWord + " — click Submit word to check it.");
        selectingEnd = false;
    }

    private void clearGridSelection() {
        for (int r = 0; r < gridCells.length; r++) {
            for (int c = 0; c < gridCells[r].length; c++) {
                if (gridCells[r][c] != null)
                    gridCells[r][c].setBackground(new Color(239, 245, 253));
            }
        }
    }

    private void submitWord() {
        String word = answerField.getText().trim().toUpperCase();
        String player = turns.currentPlayer();
        if (word.isEmpty()) {
            statusLabel.setText(" Enter a word before submitting.");
            return;
        }

        if (!wordList.contains(word)) {
            JOptionPane.showMessageDialog(this, "That word is not in the word list.");
        } else if (found.hasFound(word)) {
            JOptionPane.showMessageDialog(this, "That word has already been found.");
        } else if (!puzzle.isValidWord(word)) {
            JOptionPane.showMessageDialog(this, "The letters do not form that word in the puzzle.");
        } else {
            wordList.markFound(word);
            found.addFoundWord(word);
            history.record(word);
            scores.addPoints(player, word.length() * 10);
            statusLabel.setText(" Correct! " + player + " found " + word + ".");
            JOptionPane.showMessageDialog(this, "Correct! " + word + " found.");
        }

        answerField.setText("");
        turns.nextTurn();
        refresh();
    }

    private void showHint() {
        if (wordList.getRemainingWords().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No words remain.");
            return;
        }
        String word = wordList.getRemainingWords().get(0);
        JOptionPane.showMessageDialog(this, hints.getHint(word), "Hint", JOptionPane.INFORMATION_MESSAGE);
        refresh();
    }

    private void undoMove() {
        String word = history.undo();
        if (word == null) {
            JOptionPane.showMessageDialog(this, "There are no moves to undo.");
            return;
        }
        JOptionPane.showMessageDialog(this, "Undo requested for " + word
                + ". In this basic version, restart the game to replay it.");
        statusLabel.setText(" Undo requested for " + word + ".");
    }

    private void showStatistics() {
        int total = wordList.getAllWords().size();
        int foundCount = found.count();
        String message = "Total words: " + total
                + "\nWords found: " + foundCount
                + "\nWords remaining: " + (total - foundCount)
                + "\nHints remaining: " + hints.getHintsRemaining()
                + "\n\n" + scores.leaderboard();
        JOptionPane.showMessageDialog(this, message, "Game Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void refresh() {
        playerLabel.setText(turns.currentPlayer());
        StringBuilder text = new StringBuilder();
        for (String word : wordList.getAllWords()) {
            boolean isFound = wordList.getFoundWords().contains(word);
            text.append(isFound ? "[FOUND]  " : "[  ]     ")
                .append(word).append("\n");
        }
        text.append("\nFOUND IN ORDER\n");
        for (String word : found.getFoundWords()) text.append("  ").append(word).append("\n");
        text.append("\n").append(scores.leaderboard());
        text.append("\nHints left: ").append(hints.getHintsRemaining());
        infoArea.setText(text.toString());

        if (found.count() == wordList.getAllWords().size()) {
            JOptionPane.showMessageDialog(this, "Game completed!\n" + scores.leaderboard());
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new Module8_CompletionStatistics().setVisible(true));
    }
}
