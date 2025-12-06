package style;

import java.awt.Dimension;

/**
 * TetrisSizes holds all static dimension constants for the Tetris GUI.
 * @author Chris Chun
 * @version 1.1
 */
public final class TetrisSizes {

    /**
     * Overall application size (width x height).
     */
    public static final Dimension APP_SIZE = new Dimension(800, 800);

    /**
     * Size of the Tetris board (left panel).
     */
    public static final Dimension BOARD_SIZE = new Dimension(400, 800);

    /**
     * Number of rows in the Tetris Board.
     */
    public static final int NUM_ROWS = 20;

    /**
     * Number of columns in the Tetris Board.
     */
    public static final int NUM_COLS = 10;

    /**
     * Size of the side panel (right panel).
     */
    public static final Dimension SIDE_PANEL_SIZE = new Dimension(300, 800);

    /**
     * Size of the score display panel (bottom right).
     */
    public static final Dimension SCORE_DISP_SIZE = new Dimension(300, 300);

    /**
     * Size of the next piece display panel (top right).
     */
    public static final Dimension NEXT_PIECE_DISP_SIZE = new Dimension(300, 300);

    /**
     * Size of instructions display panel.
     */
    public static final Dimension INSTRUCTIONS_DISP_SIZE = new Dimension(300, 200);
    /**
     * Padding 10px.
     */
    public static final int P10 = 10;

    /**
     * Padding 5px.
     */
    public static final int P5 = 5;

    // Display constants


    /** X position for text. */
    public static final int TEXT_X = 10;

    /** Y position for score label. */
    public static final int SCORE_LABEL_Y = 30;

    /** Y position for score value. */
    public static final int SCORE_VALUE_Y = 60;

    /** Y position for level. */
    public static final int LEVEL_Y = 90;

    /** Y position for lines. */
    public static final int LINES_Y = 115;

    /** Border thickness. */
    public static final int BORDER_WIDTH = 2;

    // Private constructor to prevent instantiation
    private TetrisSizes() {
        super();
        throw new AssertionError("Cannot instantiate TetrisStyles");
    }

}
