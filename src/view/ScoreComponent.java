package view;

import static style.Font.F20;
import static style.Font.F18;
import static style.Font.F16;
import static style.Font.F24;

import edu.uw.tcss.model.GameEvent;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;


/**
 * <p>This tetris component is in charge of displaying the score to the player.</p>
 * @author Luke Frace
 * @author Chris Chun
 * @version 1.2
 */
public class ScoreComponent extends JPanel
        implements PropertyChangeListener {

    // Scoring constants
    /** Points added every time a piece freezes (Rule 1). */
    private static final int PIECE_FREEZE_POINTS = 4;

    /** Points for clearing 1 line. */
    private static final int SINGLE_LINE_POINTS = 40;

    /** Points for clearing 2 lines. */
    private static final int DOUBLE_LINE_POINTS = 100;

    /** Points for clearing 3 lines. */
    private static final int TRIPLE_LINE_POINTS = 300;

    /** Points for clearing 4 lines (Tetris). */
    private static final int TETRIS_POINTS = 1200;

    /** Number of lines for triple clear. */
    private static final int TRIPLE_CLEAR = 3;

    /** Number of lines for Tetris clear. */
    private static final int TETRIS_CLEAR = 4;

    /** Number of lines needed to level up. */
    private static final int LINES_PER_LEVEL = 10;

    // font positions

    /** X position for text. */
    private static final int TEXT_X = 10;

    /** Y position for score label. */
    private static final int SCORE_LABEL_Y = 30;

    /** Y position for score value. */
    private static final int SCORE_VALUE_Y = 60;

    /** Y position for level. */
    private static final int LEVEL_Y = 90;

    /** Y position for lines cleared. */
    private static final int LINES_CLEARED_Y = 115;

    /** Y position for lines to next level. */
    private static final int LINES_TO_NEXT_Y = 140;


    /**
     * Dimensions of tetris board.
     */
    private final Dimension mySize = TetrisSizes.SCORE_DISP_SIZE;

    /**
     * Current game score.
     */
    private int myScore;

    /**
     * Current game level.
     */
    private int myLevel;

    /**
     * Total lines cleared in the current game.
     */
    private int myLinesCleared;

    /**
     * Constructs a ScoreComponent.
     * @param theControls prop change enabled controls
     */
    public ScoreComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myScore = 0;
        myLevel = 1;
        myLinesCleared = 0;
        setupLayout();
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent event) {
            switch (event) {
                case final GameEvent.RowsCleared e -> {
                    updateScore(e.count());
                    repaint();
                }
                // FIX 1: Add score when a piece freezes (lands)
                case final GameEvent.FrozenBlocksChanged e -> {
                    myScore += PIECE_FREEZE_POINTS;
                    repaint();
                }
                case final GameEvent.GameStateChanged e -> {
                    if (e.newState() == edu.uw.tcss.model.GameControls.GameState.NEW) {
                        resetScore();
                        repaint();
                    }
                }
                default -> { }
            }
        }
    }

    /**
     * Updates the score based on the number of rows cleared.
     * Uses traditional Tetris scoring system with level multiplier.
     * @param theRowsCleared the number of rows cleared
     */
    private void updateScore(final int theRowsCleared) {
        // Traditional Tetris scoring
        final int basePoints = switch (theRowsCleared) {
            case 1 -> SINGLE_LINE_POINTS;
            case 2 -> DOUBLE_LINE_POINTS;
            case TRIPLE_CLEAR -> TRIPLE_LINE_POINTS;
            case TETRIS_CLEAR -> TETRIS_POINTS;
            default -> 0;
        };

        // Score increases with level
        myScore += basePoints * myLevel;
        myLinesCleared += theRowsCleared;

        // Level up every 10 lines cleared
        final int newLevel = (myLinesCleared / LINES_PER_LEVEL) + 1;
        if (newLevel > myLevel) {
            myLevel = newLevel;
        }
    }

    /**
     * Resets the score, level, and lines cleared to initial values.
     * Called when a new game starts.
     */
    private void resetScore() {
        myScore = 0;
        myLevel = 1;
        myLinesCleared = 0;
    }

    @Override
    protected void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;

        // Enable antialiasing for smooth text rendering
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw score label and value
        g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, F20));
        g2d.setColor(Color.BLACK);
        g2d.drawString("SCORE", TEXT_X, SCORE_LABEL_Y);

        g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, F24));
        g2d.drawString(String.valueOf(myScore), TEXT_X, SCORE_VALUE_Y);

        // Draw level label and value
        g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, F18));
        g2d.drawString("Level: " + myLevel, TEXT_X, LEVEL_Y);

        // Draw lines cleared
        g2d.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, F16));
        g2d.drawString("Lines: " + myLinesCleared, TEXT_X, LINES_CLEARED_Y);

        // FIX 2: Draw lines until next level
        final int linesToNextLevel = LINES_PER_LEVEL - (myLinesCleared % LINES_PER_LEVEL);
        g2d.drawString("Next Level: " + linesToNextLevel + " lines",
                TEXT_X, LINES_TO_NEXT_Y);
    }

    private void setupLayout() {
        setPreferredSize(mySize);
        setBackground(Color.WHITE);
    }

    /**
     * Gets the current score.
     * @return the current score
     */
    public int getScore() {
        return myScore;
    }

    /**
     * Gets the current level.
     * @return the current level
     */
    public int getLevel() {
        return myLevel;
    }

    /**
     * Gets the total lines cleared.
     * @return the total lines cleared
     */
    public int getLinesCleared() {
        return myLinesCleared;
    }
}