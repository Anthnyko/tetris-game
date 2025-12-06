package util;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.GameControls.Block;
import edu.uw.tcss.model.GameControls.FrozenBlocks;
import edu.uw.tcss.model.GameControls.IndividualPiece;
import edu.uw.tcss.model.GameControls.Point;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.List;
import style.TetrisColors;
import style.TetrisSizes;

/**
 * @author Chris Chun
 * Utility class to centralize game rendering logic.
 * @version 1.1
 */
public final class  Util {
    /**
     * The number of columns in the Tetris Board.
     */
    private static final int NUM_COLS = TetrisSizes.NUM_COLS;

    private Util() {
        super();
    }

    /**
     *
     * @param thePiece an individual tetris piece
     * @param thePoints a list of points.
     * @return an integer array representing the bounding box for the tetris piece.
     */
    public static Bounds computeBounds(final IndividualPiece thePiece,
                                final Point[] thePoints) {
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (final Point p : thePiece.location()) {
            minX = Math.min(minX, p.x());
            maxX = Math.max(maxX, p.x());
            minY = Math.min(minY, p.y());
            maxY = Math.max(maxY, p.y());
        }
        return new Bounds(minX, maxX, minY, maxY);
    }

    /**
     * Draw a centered tetris piece for the next piece display panel.
     * @param theG2d graphics 2d object
     * @param thePiece the tetris piece
     */
    public static void drawCenteredPiece(final Graphics2D theG2d,
                                   final IndividualPiece thePiece,
                                   final int theWidth, final int theHeight) {
        if (thePiece != null) {

            final int blockSize = Math.min(theWidth, theHeight) / 7;

            final Bounds bounds = computeBounds(thePiece, thePiece.location());

            final int minX = bounds.minX();
            final int maxX = bounds.maxX();
            final int minY = bounds.minY();
            final int maxY = bounds.maxY();

            final int startX = (theWidth - (maxX - minX + 1) * blockSize) / 2;
            final int startY = (theHeight - (maxY - minY + 1) * blockSize) / 2;


            // Draw blocks
            for (final GameControls.Point p : thePiece.location()) {
                final int x = startX + (p.x() - minX) * blockSize;
                final int y = startY + (maxY - p.y()) * blockSize;

                theG2d.setColor(TetrisColors.getColor(thePiece.block()));
                theG2d.fillRect(x, y, blockSize, blockSize);

                theG2d.setColor(Color.BLACK);
                theG2d.drawRect(x, y, blockSize, blockSize);
            }
        }
    }

    /**
     * Draws an individual tetris piece.
      * @param theG2d a 2d graphics object
     * @param thePiece an individual tetris piece.
     * @param theWidth the width in pixels of the game board.
     * @param theHeight the height in pixels of the game board.
     */
    public static void drawPiece(
            final Graphics2D theG2d,
            final IndividualPiece thePiece,
            final int theWidth,
            final int theHeight) {

        if (thePiece != null) {

            final int blockSize = theWidth / NUM_COLS;


            for (final Point p : thePiece.location()) {
                final int x = p.x() * blockSize;
                final int y = theHeight - (p.y() + 1) * blockSize;

                theG2d.setColor(TetrisColors.getColor(thePiece.block()));
                theG2d.fillRect(x, y, blockSize, blockSize);

                theG2d.setColor(Color.BLACK);
                theG2d.drawRect(x, y, blockSize, blockSize);
            }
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
    private static Point getFrozenBlockPosition(final int theCol,
                                                      final int theRow,
                                                      final int theBlockSize,
                                                      final int theBoardHeight) {
        final int x = theCol * theBlockSize;
        final int y = theBoardHeight - theBlockSize * (theRow + 1);
        return new Point(x, y);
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
                                        final FrozenBlocks theFrozenBlocks,
                                        final int theWidth,
                                        final int theHeight) {

        if (theFrozenBlocks != null) {

            final int blockSize = Math.min(theWidth, theHeight) / NUM_COLS;

            for (int i = 0; i < theFrozenBlocks.blocks().size(); i++) {

                final Block[] row = theFrozenBlocks.blocks().get(i);

                for (int j = 0; j < row.length; j++) {

                    final Block block = row[j];

                    // skip null blocks
                    if (block != null) {

                        // calculate block position
                        final Point coord =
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

    /**
     * Creates a blank board with no frozen tetris pieces.
     * @param theBoardWidth game board width
     * @param theBoardHeight game board height
     * @return an empty mxn matrix of frozen blocks
     */
    public static FrozenBlocks createNewFrozenBlocks(
            final int theBoardWidth,
            final int theBoardHeight) {
        final Block[][] frozenBlocks = new Block[theBoardHeight][theBoardWidth];
        return new FrozenBlocks(List.of(frozenBlocks));
    }

    /**
     * Record to hold object bounding boxes.
     * @param minX the min x value of bounding box
     * @param maxX the max x value of the bounding box
     * @param minY the min y value of the bounding box
     * @param maxY the max y value of the bounding box
     */
    public record Bounds(int minX, int maxX, int minY, int maxY) { }


}
