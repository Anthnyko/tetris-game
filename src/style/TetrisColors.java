package style;

import edu.uw.tcss.model.GameControls.Block;
import java.awt.Color;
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
}
