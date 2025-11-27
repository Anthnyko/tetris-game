package view;

//Global Game Constants
import static view.GlobalConst.LOGGER;

import edu.uw.tcss.model.GameEvent;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.beans.PropertyChangeEvent;
import java.io.Serial;
import java.util.Arrays;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Graphical user interface for the tetris game. Holds and manages
 * all the subcomponents.
 * @author Chris Chun , ...
 * @author ...
 * @version Winter 2025
 */
public class TetrisGui extends JPanel {

    @Serial
    private static final long serialVersionUID = -4024144513823395712L;

    // constants to capture screen dimensions
    /** A ToolKit. */
    private static final Toolkit KIT = Toolkit.getDefaultToolkit();

    /** The Dimension of the screen. */
    private static final Dimension SCREEN_SIZE = KIT.getScreenSize();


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
     * Container Class that houses all the subcomponents of
     * the tetris game: The Tetris Board, The Score Display, The Next Piece Display.
     * @param theGameControls An interface that syncs the game controls with event changes, and
     *                        has the ability to modify the game state properties.
     */
    public TetrisGui(final PropertyChangeEnabledGameControls theGameControls) {
        super(new BorderLayout());
        myGame = theGameControls;
        myBoardComponent = new TetrisBoardComponent(theGameControls);
        mySidePanel = new  SidePanelComponent(theGameControls);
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
    public static void startGame(final PropertyChangeEnabledGameControls theGameControls) {
        final JFrame frame = new JFrame("Group 4 Tetris Game");
        final Timer timer = new Timer(1000, e -> theGameControls.step());
        // exit application on close
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // don't allow resize
        frame.setResizable(false);

        // attach the menu
        frame.setJMenuBar(MenuBuilder.createMenuBar(frame, theGameControls, timer));

        theGameControls.newGame();

        final TetrisGui tetrisGui = new TetrisGui(theGameControls);
        timer.start();

        frame.setContentPane(tetrisGui);

        // position the frame in the center of the screen
        frame.pack();
        frame.setLocation(SCREEN_SIZE.width / 2 - frame.getWidth() / 2,
                SCREEN_SIZE.height / 2 - frame.getHeight() / 2);

        frame.setVisible(true);
    }

    /**
     * Print change events as they occur in the game.
     * @param theEvt Change events that occur in the game.
     */
    private void printEventChanges(final PropertyChangeEvent theEvt) {
        if (theEvt.getNewValue() instanceof final GameEvent event) {
            switch (event) {
                case final GameEvent.GameStateChanged e ->
                    LOGGER.info("State: " + e.newState());

                case final GameEvent.CurrentPieceChanged e ->
                    LOGGER.info("Piece at: "
                                + Arrays.toString(e.piece().location()));

                case final GameEvent.RowsCleared e ->
                    LOGGER.info("Cleared " + e.count() + " rows!");

                default -> { }
            }
        }

    }

    /**
     * Add Listeners to subcomponents here.
     * Allow printEventChanges to subscribe to event changes.
     */
    private void addListeners() {
        myGame.addPropertyChangeListener(myBoardComponent);
    }

    /**
     * Set up the layout for this component.
     */
    private void setupLayout() {
        add(myBoardComponent, BorderLayout.WEST);
        add(mySidePanel, BorderLayout.EAST);
    }
}
