package view;

//Global Game Constants
//import static view.GlobalConst.LOGGER;
import static style.TetrisSizes.P10;
import static style.TetrisSizes.P5;
//import static view.GlobalConst.LOGGER;

import edu.uw.tcss.model.GameEvent;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import edu.uw.tcss.model.TetrisGame;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import util.AudioPlayer;

/**
 * Graphical user interface for the tetris game. Holds and manages
 * all the subcomponents.
 * @author Chris Chun , ...
 * @author ...
 * @version Winter 2025
 */
public class TetrisGui extends JPanel
    implements  PropertyChangeListener {

    @Serial
    private static final long serialVersionUID = -4024144513823395712L;

    // constants to capture screen dimensions
    /** A ToolKit. */
    private static final Toolkit KIT = Toolkit.getDefaultToolkit();

    /** The Dimension of the screen. */
    private static final Dimension SCREEN_SIZE = KIT.getScreenSize();

    /**
     * Swing Timer to control game start, pause.
     */
    private final Timer myTimer;

    /**
     * The Board Component of the Tetris Game.
     */
    private final TetrisBoardComponent myBoardComponent;

    /**
     * Side Panel that houses the Score and NextPiece Components.
     */
    private final SidePanelComponent mySidePanel;

    /**
     *
     */
    private final PropertyChangeEnabledGameControls myGame;

    /**
     *
     */
    private final AudioPlayer myBGM = new AudioPlayer("/resources/tetris_bgm1.wav", true);



    /**
     * Container Class that houses all the subcomponents of
     * the tetris game: The Tetris Board, The Score Display, The Next Piece Display.
     * @param theGameControls An interface that syncs the game controls with event changes, and
     *                        has the ability to modify the game state properties.
     */
    public TetrisGui(final PropertyChangeEnabledGameControls theGameControls,
                     final Timer theTimer) {
        super(new BorderLayout());
        myGame = theGameControls;
        myBoardComponent = new TetrisBoardComponent();
        mySidePanel = new  SidePanelComponent(theGameControls, theTimer);
        myTimer = theTimer;
        setupLayout();
        addListeners();
    }

    /**
     * Create the GUI and show it.  For thread safety,
     * this method should be invoked from the
     * event-dispatching thread.
     * <p>
     * NOTE: This is the place where all the parts and pieces of this project are in
     *      the same place. This is where we should instantiate our Model and add it to the
     *      controller and view.
     */
    public static void launchGui() {
        final JFrame frame = new JFrame("Group 4 Tetris Game");

        final PropertyChangeEnabledGameControls game = new TetrisGame();

        final Timer timer = new Timer(1000, e -> game.step());
        // exit application on close
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // don't allow resize
        frame.setResizable(false);

        // attach the menu
        frame.setJMenuBar(MenuBuilder.createMenuBar(frame, game, timer));

        final TetrisGui tetrisGui = new TetrisGui(game, timer);

        frame.setContentPane(tetrisGui);

        // position the frame in the center of the screen
        frame.pack();
        frame.setLocation(SCREEN_SIZE.width / 2 - frame.getWidth() / 2,
                SCREEN_SIZE.height / 2 - frame.getHeight() / 2);

        frame.setVisible(true);

        // Add key listener to the frame
        frame.addKeyListener(tetrisGui.new MyKeyAdapter());

        timer.start();
    }

    /**
     * Add Listeners to subcomponents here.
     */
    private void addListeners() {
        myGame.addPropertyChangeListener(myBoardComponent);
        myGame.addPropertyChangeListener(mySidePanel.getNextPieceComponent());
        myGame.addPropertyChangeListener(this);
    }

    /**
     * Set up the layout for this component.
     */
    private void setupLayout() {
        // wrapper to add padding to the game board.
        final JPanel gameBoardWrapper = new JPanel(new BorderLayout());
        gameBoardWrapper.setBorder(new EmptyBorder(P10, P10, P10, P5));
        gameBoardWrapper.add(myBoardComponent, BorderLayout.CENTER);

        add(gameBoardWrapper, BorderLayout.WEST);
        add(mySidePanel, BorderLayout.EAST);
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (theEvent.getNewValue() instanceof final GameEvent.GameStateChanged event) {
            switch (event.newState()) {
                case PAUSED -> handlePause();
                case OVER -> handleGameOver();
                case RUNNING -> handleRun();
                default -> { }

            }
        }
    }

    /**
     * Handle Game over event.
     */
    private void handleGameOver() {
        myBGM.stopBGM();
        AudioPlayer.playSound("/resources/game_over.wav");

        // show the game over dialog.
        JOptionPane.showMessageDialog(JOptionPane.getFrameForComponent(this),
                "Game Over!");

        // stop the timer
        myTimer.stop();
    }

    /**
     * Handles Pause popup.
     */
    private void handlePause() {
        JOptionPane.showMessageDialog(
                JOptionPane.getFrameForComponent(this),
                "PAUSED"
        );
        AudioPlayer.playSound("/resources/pause_sound.wav");
        myTimer.stop();
        myBGM.stopBGM();
    }


    private void handleRun() {
        if (!myBGM.isMuted()) {
            myBGM.loopBGM();
        }
        myTimer.start();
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
                case KeyEvent.VK_SPACE -> {
                    AudioPlayer.playSound("/resources/fah.wav");
                    myGame.drop();
                }
                case KeyEvent.VK_P -> myGame.togglePause();
                case KeyEvent.VK_M ->  AudioPlayer.toggleMute();
                default -> { }
            }
        }
    }
}
