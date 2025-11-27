package view;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.GameEvent;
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
import util.Util;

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

    /** The piece to display. */
    private GameControls.IndividualPiece myPiece;

    /**
     *
     * @param theControls the interface controls for the game.
     */
    public NextPieceComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myPiece = null;
        setupLayout();
    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent event) {
            if ("NextPieceChanged".equals(theEvent.getPropertyName())) {
                myPiece = (GameControls.IndividualPiece) theEvent.getNewValue();
                repaint(); // trigger redraw
            }
        }
    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        if (myPiece != null) {
            final Graphics2D g2d = (Graphics2D) theGraphics;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            drawTetrisPiece(g2d, myPiece);
        }
    }

    /** Computes the bounds of the tetris piece. */
    private Bounds computeBounds(final GameControls.Point[] thePoints) {
        final int[] bounds = Util.computeBounds(myPiece, thePoints);
        final int minX = 0;
        final int maxX = 1;
        final int minY = 2;
        final int maxY = 3;
        return new Bounds(bounds[minX], bounds[maxX], bounds[minY], bounds[maxY]);
    }

    /** Draws the piece blocks with outlines. */
    private void drawTetrisPiece(final Graphics2D theG2d,
                                 final GameControls.IndividualPiece thePiece) {
        final int blockSize = Math.min(getWidth(), getHeight()) / 7;

        final Bounds bounds = computeBounds(myPiece.location());
        final int minX = bounds.minX;
        final int maxX = bounds.maxX;
        final int minY = bounds.minY;
        final int maxY = bounds.maxY;

        final int pieceWidth = (maxX - minX) + 1;
        final int pieceHeight = (maxY - minY) + 1;

        final int offsetX = (getWidth() - pieceWidth * blockSize) / 2;
        final int offsetY = (getHeight() - pieceHeight * blockSize) / 2;

        final Graphics2D g2d = (Graphics2D) theG2d.create();

        g2d.translate(offsetX - minX * blockSize, offsetY + minY * blockSize);

        final int utilWidth  = blockSize * 10;                     // sets Util's blockSize
        final int utilHeight = pieceHeight * blockSize;       // bottom-up space
        Util.drawPiece(theG2d, myPiece, utilWidth, utilHeight);

        g2d.dispose();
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
