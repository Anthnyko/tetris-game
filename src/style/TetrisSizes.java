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
     * Size of the side panel (right panel).
     */
    public static final Dimension SIDE_PANEL_SIZE = new Dimension(300, 800);

    /**
     * Padding inside the side panel.
     */
    public static final int SIDE_PANEL_PADDING = 20;

    /**
     * Size of the score display panel (bottom right).
     */
    public static final Dimension SCORE_DISP_SIZE = new Dimension(400, 400);

    /**
     * Size of the next piece display panel (top right).
     */
    public static final Dimension NEXT_PIECE_DISP_SIZE = new Dimension(400, 400);

    // Private constructor to prevent instantiation
    private TetrisSizes() {
        super();
        throw new AssertionError("Cannot instantiate TetrisStyles");
    }
}
