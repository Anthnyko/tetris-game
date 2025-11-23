package view;

import static view.GlobalConst.LOGGER;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.GameEvent;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Arrays;
import javax.swing.JPanel;
import style.TetrisSizes;
import util.Util;

/**
 * The Tetris Game board.
 * @author Chris Chun
 * @version 1.1
 */
public class TetrisBoardComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Dimensions of tetris board.
     */
    private static final Dimension SIZE = TetrisSizes.BOARD_SIZE;

    /**
     * The Game Controls
     */
    private final PropertyChangeEnabledGameControls myGame;

    /**
     * Current Tetris Piece
     */
    private GameControls.IndividualPiece myPiece;

    /**
     *
     * @param theControls interface for updating game state.
     */
    public TetrisBoardComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGame = theControls;
        setupLayout();
        bindKeyListeners();
    }


    private void setupLayout() {
        setPreferredSize(SIZE);
        setBackground(Color.PINK);
        repaint();
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent event) {
            switch (event) {
                case final GameEvent.GameStateChanged e ->
                    LOGGER.info("State: " + e.newState());

                case final GameEvent.CurrentPieceChanged e ->
                    LOGGER.info("Piece at: "
                                +  Arrays.toString(e.piece().location()));

                case final GameEvent.RowsCleared e ->
                    LOGGER.info("Cleared " + e.count() + " rows!");

                default -> { }
            }
        }
    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;

        // for better graphics display
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // a collection of tetris pieces to render for sprint1
        final GameControls.IndividualPiece[] pieces = Sprint1.pieces();

        // a collection of frozen blocks to render for sprint 1;
        final GameControls.FrozenBlocks frozenBlocks = Sprint1.frozenBlocks();

        final int boardWidth = getWidth();
        final int boardHeight = getHeight();

        // draw the pieces
        for (final GameControls.IndividualPiece block : pieces) {
            Util.drawPiece(g2d, block, boardWidth, boardHeight);
        }
        // draw the frozen pieces.
        Util.drawFrozenBlocks(g2d, frozenBlocks, boardWidth, boardHeight);
    }

    /**
     * Add key Listeners.
     */
    private void bindKeyListeners() {
        addKeyListener(new MyKeyAdapter());
    }


    /**
     * Helper Class to define behavior for each key event.
     */
    private final class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(final KeyEvent theKeyEvent) {
            switch (theKeyEvent.getKeyCode()) {
                case KeyEvent.VK_LEFT -> myGame.left();
                case KeyEvent.VK_RIGHT -> myGame.right();
                case KeyEvent.VK_DOWN -> myGame.down();
                case KeyEvent.VK_UP, KeyEvent.VK_X -> myGame.rotateCW();  // Multiple keys!
                case KeyEvent.VK_Z -> myGame.rotateCCW();
                case KeyEvent.VK_SPACE -> myGame.drop();
                case KeyEvent.VK_P -> myGame.togglePause();
                default -> { }
            }
        }
    }
}
