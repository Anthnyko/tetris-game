package view;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;

/**
 * <p>This Component is in charge of displaying the next tetris piece to the player.<p/>
 * @author Chris Chun, Anthony Co
 * @version  Sprint1
 */
public class NextPieceComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Model Content.
     */
    private final Dimension myDimension = TetrisSizes.NEXT_PIECE_DISP_SIZE;

    /**
     * Model Context.
     */
    private final PropertyChangeEnabledGameControls myGameControls;

    /** The piece to display (mock T block for now). */
    private final GameControls.IndividualPiece myPiece;

    /**
     *
     * @param theControls the interface controls for the game.
     */
    public NextPieceComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGameControls = theControls;
        setupLayout();
        // Mock T-tetromino definition
        myPiece = new GameControls.IndividualPiece(
                new GameControls.Point[] {
                    new GameControls.Point(0, 1), // left
                    new GameControls.Point(1, 1), // center
                    new GameControls.Point(2, 1), // right
                    new GameControls.Point(1, 0)  // bottom
                },
                GameControls.Block.T
        );
    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {


    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;
        // for better graphics display
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawPiece(g2d, myPiece);
    }

    /** Computes the bounds of the tetris piece. */
    private Bounds computeBounds(final GameControls.Point[] thePoints) {
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (final GameControls.Point p : myPiece.location()) {
            minX = Math.min(minX, p.x());
            maxX = Math.max(maxX, p.x());
            minY = Math.min(minY, p.y());
            maxY = Math.max(maxY, p.y());
        }
        return new Bounds(minX, maxX, minY, maxY);
    }

    /** Draws the piece blocks with outlines. */
    private void drawPiece(final Graphics2D theG2d, final GameControls.IndividualPiece thePiece) {
        final int blockSize = Math.min(getWidth(), getHeight()) / 7;

        final Bounds bounds = computeBounds(myPiece.location());
        final int minX = bounds.minX;
        final int maxX = bounds.maxX;
        final int minY = bounds.minY;
        final int maxY = bounds.maxY;

        final int startX = (getWidth() - (maxX - minX + 1) * blockSize) / 2;
        final int startY = (getHeight() - (maxY - minY + 1) * blockSize) / 2;

        // Draw blocks
        theG2d.setColor(Color.MAGENTA); // later: map from piece.block()
        for (final GameControls.Point p : thePiece.location()) {
            final int x = startX + (p.x() - minX) * blockSize;
            final int y = startY + (p.y() - minY) * blockSize;
            theG2d.fillRect(x, y, blockSize, blockSize);
            theG2d.setColor(Color.BLACK);
            theG2d.drawRect(x, y, blockSize, blockSize);
            theG2d.setColor(Color.MAGENTA);
        }
    }

    /**
     * Set up this components' layout.
     */
    private void setupLayout() {
        setOpaque(true);
        setPreferredSize(myDimension);
        setBackground(Color.BLUE);

    }

    private record Bounds(int minX, int maxX, int minY, int maxY) { }
}
