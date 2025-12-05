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

import style.TetrisColors;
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

    /** The piece to display in the Next Piece window. */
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

            switch (event) {

                case final GameEvent.CurrentPieceChanged e -> {
                    if (myPiece == null) {
                        // only trigger repaint when current piece changes
                        // at the beginning of the game.
                        myPiece = e.piece();
                        repaint();
                    }
                }

                case final GameEvent.NextPieceChanged e -> {
                    // repaint every time the next piece changes.
                    myPiece = e.piece();
                    repaint();
                }

                case final GameEvent.GameStateChanged e -> {
                    if (e.newState().equals(GameControls.GameState.OVER)) {
                        myPiece = null;
                    }
                }
                default -> { }

            }
        }
    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        TetrisColors.paintBackground(g2d, getWidth(), getHeight());
        Util.drawCenteredPiece(g2d, myPiece, getWidth(), getHeight());
    }

    /**
     * Set up this components' layout.
     */
    private void setupLayout() {
        setOpaque(true);
        setPreferredSize(myDimension);
        setBackground(Color.BLUE);
        setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK, 2, true));
    }

}
