package view;

//import static view.GlobalConst.LOGGER;

import edu.uw.tcss.model.GameControls.FrozenBlocks;
import edu.uw.tcss.model.GameControls.GameState;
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
import javax.swing.Timer;
import style.TetrisColors;
import style.TetrisSizes;
import util.AudioPlayer;
import util.BoardBackgroundEffects;
import util.Util;

/**
 * The Tetris Game board.
 * @author Chris Chun
 * @version 1.1
 */
public class TetrisBoardComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Animation Timer delay
     */
    private static final int MY_TIMER_DELAY = 60;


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
     * Timer for animation of worry and panic states
     */
    private final Timer myAnimationTimer;

    /**
     * Frozen Pieces
     */
    private FrozenBlocks myFrozenBlocks;

    /**
     * Current Game state: NEW, RUNNING, PANIC, WORRY, etc.
     */
    private  GameState myGameState = GameState.NEW;


    /**
     *
     */
    public TetrisBoardComponent() {
        super();
        myFrozenBlocks =  Util.createNewFrozenBlocks(NUM_COLS, NUM_ROWS);
        setupLayout();
        myAnimationTimer = new Timer(MY_TIMER_DELAY, e -> this.repaint());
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
        setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK, 2, true));
        repaint();
    }

    private void setFrozenBlocks(final FrozenBlocks theFrozenBlocks) {
        myFrozenBlocks = theFrozenBlocks;
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent event) {
            switch (event) {
                case final GameEvent.GameStateChanged e -> handleGameStateChange(e);
                case final GameEvent.CurrentPieceChanged e -> handlePieceChangeEvent(e);
                case final GameEvent.FrozenBlocksChanged e -> handleFrozenBlocksChangeEvent(e);
                case final GameEvent.RowsCleared e -> handleRowsClearedSoundFx(e.count());
                default -> { }
            }
        }
    }

    private void setMyGameState(final GameState theGameState) {
        this.myGameState = theGameState;
    }

    private void handlePieceChangeEvent(final GameEvent.CurrentPieceChanged thePiece) {
        setMyPiece(thePiece.piece());
        repaint();
    }
    private void handleFrozenBlocksChangeEvent(
            final GameEvent.FrozenBlocksChanged theFrozenBlocksChange) {
        setFrozenBlocks(theFrozenBlocksChange.blocks());
        AudioPlayer.playSound("/resources/frozen.wav");
        repaint();
    }



    /**
     *
     * @param theEvent a game state change event.
     */
    private void handleGameStateChange(final GameEvent.GameStateChanged theEvent) {
        // create new blank frozen blocks object all filled with null
        setMyGameState(theEvent.newState());
        switch (myGameState) {
            case NEW -> {
                myAnimationTimer.stop();
                setFrozenBlocks(Util.createNewFrozenBlocks(NUM_COLS, NUM_ROWS));
            }
            case WORRY, PANIC -> myAnimationTimer.start();
            case OVER -> {
                setFrozenBlocks(null);
                setMyPiece(null);
            }
            default -> { }
        }
    }

    @Override
    public void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final Graphics2D g2d = (Graphics2D) theGraphics;
        // for better graphics display
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        TetrisColors.paintBackground(g2d, getWidth(), getHeight());

        if (myGameState == GameState.PANIC ||  myGameState == GameState.WORRY) {
            BoardBackgroundEffects
                    .paintPanicOrWorryBackground(myGameState, getWidth(), getHeight(), g2d);
        }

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
