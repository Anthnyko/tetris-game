package view;

import static style.Font.F24;
import static style.Font.F32;
import static style.Font.F34;

import edu.uw.tcss.model.GameControls.GameState;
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
import javax.swing.Timer;
import style.TetrisSizes;


/**
 * <p>This tetris component is in charge of displaying the score to the player.</p>
 * @author Luke Frace
 * @author Chris Chun
 * @version 1.2
 */
public class ScoreComponent extends JPanel
        implements PropertyChangeListener {
    /**
     * Time delay increments
     */
    private static final int[] STANDARD_DELAYS = {
        800, 717, 633, 550, 467, 383, 300, 217, 183, // Levels 1-9
        167, 150, 133, 117, 100, 83, 83, 83, 83, 83, // Levels 10-19
        50, 50, 50, 50, 50, 50, 50, 50, 50, 50,     // Levels 20-29
        17 // Max Speed for Level 30+
    };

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
     * Game Timer to speed up game play.
     */
    private final Timer myGameTimer;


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
     * Boolean flag for when to add frozen block score.
     */
    private boolean myNewGame;

    /**
     * Constructs a ScoreComponent.
     * @param theControls prop change enabled controls
     */
    public ScoreComponent(final PropertyChangeEnabledGameControls theControls,
                          final Timer theTimer) {
        super();
        myScore = 0;
        myLevel = 1;
        myLinesCleared = 0;
        myGameTimer = theTimer;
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
                    if (!myNewGame) {
                        myScore += PIECE_FREEZE_POINTS;
                        repaint();
                    } else {
                        myNewGame = false;
                    }
                }
                case final GameEvent.GameStateChanged e -> {
                    if (e.newState() == GameState.NEW) {
                        resetScore();
                        myNewGame = true;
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
            updateGameSpeed();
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

        // Gradient background
        final Color top = new Color(20, 20, 20);
        final Color bottom = new Color(50, 50, 50);
        g2d.setPaint(new java.awt.GradientPaint(0, 0, top, 0, getHeight(), bottom));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Draw each line using helper
        drawCenteredText(g2d, "SCORE", F24, SCORE_LABEL_Y);
        drawCenteredText(g2d, String.valueOf(myScore), F34, SCORE_VALUE_Y);
        drawCenteredText(g2d, "Level: " + myLevel, F24, LEVEL_Y);
        drawCenteredText(g2d, "Lines: " + myLinesCleared, F32, LINES_CLEARED_Y);

        final int linesToNextLevel = LINES_PER_LEVEL - (myLinesCleared % LINES_PER_LEVEL);
        drawCenteredText(g2d, "Next Level: " + linesToNextLevel + " lines",
                F32, LINES_TO_NEXT_Y);
    }

    /**
     * Helper method to draw centered white text at a given Y position.
     */
    private void drawCenteredText(
            final Graphics2D theG2d,
            final String theText,
            final int theFontSize,
            final int theY) {
        theG2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, theFontSize));
        theG2d.setColor(Color.WHITE);
        final int textWidth = theG2d.getFontMetrics().stringWidth(theText);
        final int x = (getWidth() - textWidth) / 2;
        theG2d.drawString(theText, x, theY);
    }

    private void setupLayout() {
        setPreferredSize(mySize);
        setBackground(Color.BLACK); // fallback if gradient fails
        setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK, 2, true));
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

    /**
     * Calculates the new delay based on the current level and updates the game timer.
     */
    private void updateGameSpeed() {
        final int delayIndex = Math.min(myLevel - 1, STANDARD_DELAYS.length - 1);
        final int newDelay = STANDARD_DELAYS[delayIndex];
        myGameTimer.setDelay(newDelay);
    }
}