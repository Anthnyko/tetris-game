package util;


//import static view.GlobalConst.LOGGER;
import edu.uw.tcss.model.GameControls;
import java.awt.Color;
import java.awt.Graphics2D;
import style.TetrisColors;

/**
 * @author Chris Chun
 * Utility class to centralize game rendering logic.
 * @version 1.1
 */
public final class Util {
    private Util() {
        super();
    }

    /**
     *
     * @param thePiece an individual tetris piece
     * @param thePoints a list of points.
     * @return an integer array representing the bounding box for the tetris piece.
     */
    public static int[] computeBounds(final GameControls.IndividualPiece thePiece,
                                final GameControls.Point[] thePoints) {
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (final GameControls.Point p : thePiece.location()) {
            minX = Math.min(minX, p.x());
            maxX = Math.max(maxX, p.x());
            minY = Math.min(minY, p.y());
            maxY = Math.max(maxY, p.y());
        }
        return new int[] {minX, maxX, minY, maxY};
    }

    /**
     * Draws an individual tetris piece.
      * @param theG2d a 2d graphics object
     * @param thePiece an individual tetris piece.
     * @param theWidth the width of the game board.
     * @param theHeight the height of the game board.
     */
    public static void drawPiece(
            final Graphics2D theG2d,
            final GameControls.IndividualPiece thePiece,
            final int theWidth,
            final int theHeight
    ) {

        final int blockSize = theWidth / 10; // this should be dynamic later.

        for (final GameControls.Point p : thePiece.location()) {
            final int x = p.x() * blockSize;
            final int y = theHeight - (p.y() + 1) * blockSize;

            theG2d.setColor(TetrisColors.getColor(thePiece.block()));
            theG2d.fillRect(x, y, blockSize, blockSize);

            theG2d.setColor(Color.BLACK);
            theG2d.drawRect(x, y, blockSize, blockSize);
        }

    }

    /**
     * This method calculates the frozen block position in the game board.
     * Frozen Blocks appear on the bottom of the game board.
     * The blocks x,y position is calculated using the blocks row, column
     * index in the frozen blocks' matrix.
     * @param theCol the column of the frozen tetris block
     *               (each tetris piece is composed of 4 blocks)
     * @param theRow The row of the tetris block
     * @param theBlockSize The dimensions of the square block
     * @param theBoardHeight The height of the game board.
     * @return A Point record containing the x,y position of the block.
     */
    private static GameControls.Point getFrozenBlockPosition(final int theCol,
                                                      final int theRow,
                                                      final int theBlockSize,
                                                      final int theBoardHeight) {
        final int x = theCol * theBlockSize;
        final int y = theBoardHeight - theBlockSize * (theRow + 1);
        return new GameControls.Point(x, y);
    }

    /**
     * This method draws the frozen blocks.
     * The frozen blocks are an m x n matrix stack of the
     * game board containing the frozen pieces.
     * @param theG2d A graphics 2d object
     * @param theFrozenBlocks FrozenBlocks object
     * @param theWidth  The width of the panel
     * @param theHeight The height of the panel
     */
    public static void drawFrozenBlocks(final Graphics2D theG2d,
                                        final GameControls.FrozenBlocks theFrozenBlocks,
                                        final int theWidth,
                                        final int theHeight
    ) {

        final int blockSize = Math.min(theWidth, theHeight) / 10;

        for (int i = 0; i < theFrozenBlocks.blocks().size(); i++) {

            final GameControls.Block[] row = theFrozenBlocks.blocks().get(i);

            for (int j = 0; j < row.length; j++) {

                final GameControls.Block block = row[j];

                // skip null blocks
                if (block != null) {

                    // calculate block position
                    final GameControls.Point coord =
                            getFrozenBlockPosition(j, i, blockSize, theHeight);

                    // fill the block with a color defined in the styles package
                    theG2d.setColor(TetrisColors.getColor(block));
                    theG2d.fillRect(coord.x(), coord.y(), blockSize, blockSize);

                    // fill the outline color of the block.
                    theG2d.setColor(Color.BLACK);
                    theG2d.drawRect(coord.x(), coord.y(), blockSize, blockSize);

                }
            }
        }

    }
}
