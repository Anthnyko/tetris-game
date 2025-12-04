package view;

import static view.GlobalConst.LOGGER;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.GameControls.FrozenBlocks;
import edu.uw.tcss.model.GameControls.IndividualPiece;
import edu.uw.tcss.model.GameEvent;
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
import util.AudioPlayer;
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
     * Dimensions of the Tetris Board (rows x cols)
     */
    private static final int NUM_ROWS = TetrisSizes.NUM_ROWS;

    /**
     * Number of columns of the Tetris Board
     */
    private static final int NUM_COLS = TetrisSizes.NUM_COLS;

    /**
     * Current Tetris Piece
     */
    private IndividualPiece myPiece;

    /**
     * Frozen Pieces
     */
    private FrozenBlocks myFrozenBlocks;

    /**
     *
     */
    public TetrisBoardComponent() {
        super();
        myFrozenBlocks =  Util.createNewFrozenBlocks(NUM_COLS, NUM_ROWS);
        setupLayout();
    }

    /**
     * Update currently active Tetris Piece
     * @param thePiece the new state of the tetris piece.
     */
    private void setMyPiece(final IndividualPiece thePiece) {
        myPiece = thePiece;
    }

    private void setupLayout() {
        setOpaque(true);
        setPreferredSize(SIZE);
        setBackground(Color.PINK); // default color before gradient repaint
        repaint();
    }

    private void setFrozenBlocks(final FrozenBlocks theFrozenBlocks) {
        myFrozenBlocks = theFrozenBlocks;
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent event) {
            switch (event) {
                case final GameEvent.GameStateChanged e -> {
                    // create new blank frozen blocks object all filled with null
                    if (e.newState().equals(GameControls.GameState.NEW)) {
                        myFrozenBlocks =
                                Util.createNewFrozenBlocks(NUM_COLS, NUM_ROWS);
                    } else if (e.newState().equals(GameControls.GameState.OVER)) {
                        myFrozenBlocks = null;
                        myPiece = null;
                    }
                }

                case final GameEvent.CurrentPieceChanged e -> {

                    // update current piece information
                    setMyPiece(e.piece());
                    repaint();
                }

                case final GameEvent.FrozenBlocksChanged e -> {
                    setFrozenBlocks(e.blocks());
                    AudioPlayer.playSound("/resources/frozen.wav");
                    repaint();
                }
                case final GameEvent.RowsCleared e -> {
                    LOGGER.info("Cleared " + e.count() + " rows!");
//                    AudioPlayer.playSound("/resources/fah.wav");
                    handleRowsClearedSoundFx(e.count());
                }

                default -> { }
            }
        }
    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;
        TetrisColors.paintBackground(g2d, getWidth(), getHeight());

        // for better graphics display
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        final int boardWidth = getWidth();
        final int boardHeight = getHeight();

        // draw current tetris the pieces
        Util.drawPiece(g2d, myPiece, boardWidth, boardHeight);

        // draw the frozen pieces.
        Util.drawFrozenBlocks(g2d, myFrozenBlocks, boardWidth, boardHeight);
    }

    private static void handleRowsClearedSoundFx(final int theRowsCleared) {

        if (theRowsCleared == 1) {
            AudioPlayer.playSound("/resources/1_row_cleared.wav");
        } else
            if (theRowsCleared == 2) {
                AudioPlayer.playSound("/resources/game-bonus.wav");
            } else {
                // play FAH sound for 3 or more blocks cleared
                AudioPlayer.playSound("/resources/fah.wav");
            }

    }

}
