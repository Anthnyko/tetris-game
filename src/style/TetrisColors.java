package style;

import edu.uw.tcss.model.GameControls.Block;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.LinearGradientPaint;
import java.util.EnumMap;

/**
 * This class is utility class defining all stylized coloring of the Tetris Game.
 * @author Chris Chun, Anthony, Marc, Luke
 * @version 1.1
 */
public final class TetrisColors {

    /**
     * Map of all the colors for each Tetris
     */
    private static final EnumMap<Block, Color> BLOCK_COLORS =
            new EnumMap<>(Block.class);

    static {
        BLOCK_COLORS.put(Block.I, Color.CYAN);
        BLOCK_COLORS.put(Block.J, Color.BLUE);
        BLOCK_COLORS.put(Block.L, Color.ORANGE);
        BLOCK_COLORS.put(Block.O, Color.YELLOW);
        BLOCK_COLORS.put(Block.S, Color.GREEN);
        BLOCK_COLORS.put(Block.T, Color.MAGENTA);
        BLOCK_COLORS.put(Block.Z, Color.RED);
    }

    /**
     * Purple for top of gradient.
     */
    private static final Color PURPLE = new Color(131, 58, 180);

    /**
     * Red for middle part of gradient.
     */
    private static final Color RED = new Color(253, 29, 29);

    /**
     * Yellow for bottom part of gradient.s
     */
    private static final Color YELLOW = new Color(252, 176, 69);


    // Prevent instantiation
    private TetrisColors() {
        super();
    }


    /**
     *
     * @param theBlock Enum Block Class
     * @return Enum Color Class.
     */
    public static Color getColor(final Block theBlock) {
        return BLOCK_COLORS.get(theBlock);
    }

    /**
     * draw a linear gradient for the tetris board.
     * @param theG2d graphics 2d object
     * @param theWidth the width of game board
     * @param theHeight the height of the game board
     */
    public static void paintBackground(final Graphics2D theG2d,
                                       final int theWidth,
                                       final int theHeight) {

        // Create a scaled gradient for this specific size
        final LinearGradientPaint paint = new LinearGradientPaint(
                0f, 0f,
                0f, theHeight,
                new float[] {0f, 0.5f, 1f },
                new Color[] {PURPLE, RED, YELLOW}
        );

        theG2d.setPaint(paint);
        theG2d.fillRect(0, 0, theWidth, theHeight);
        // ----------------------------------------
    }
}
