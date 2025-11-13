package view;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import edu.uw.tcss.model.TetrisGame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;
import java.io.Serial;

/**
 * Graphical user interface for the sketch pad application. Holds and manages
 * all the subcomponents.
 *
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
     * Instance of the tetris game.
     */
//    private final TetrisGame myGame;

    /**
     * The Board Component of the Tetris Game.
     */
    private final TetrisBoardComponent myBoardComponent;

    /**
     * The Next Piece Display Component.
     * Displays what the next piece is to the player.
     */
    private final  NextPieceComponent myNextPieceComponent;

    /**
     * The Score Component of the GUI layout.
     * Displays what the score is to the player.
     */
    private final ScoreComponent myScoreComponent;

    /**
     *
     */
    private PropertyChangeEnabledGameControls myGameControls;
    /**
     * Container Class that houses all the subcomponents of
     * the tetris game: The Tetris Board, The Score Display, The Next Piece Display.
     * @param theGameControls An interface that syncs the game controls with event changes, and
     *                        has the ability to modify the game state properties.
     */
    public TetrisGui(final PropertyChangeEnabledGameControls theGameControls) {
        super(new BorderLayout());
        myBoardComponent = new TetrisBoardComponent(theGameControls);
        myNextPieceComponent = new NextPieceComponent(theGameControls);
        myScoreComponent = new ScoreComponent(theGameControls);
        addLayoutComponents();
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
    public static void startGame() {
        final JFrame frame = new JFrame("Sketch to your heart's delight");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //The Model
        final PropertyChangeEnabledGameControls gameControls = new TetrisGame();


        final TetrisGui sketchPad = new TetrisGui(gameControls);

        frame.setContentPane(sketchPad);

        // position the frame in the center of the screen
        frame.pack();
        frame.setLocation(SCREEN_SIZE.width / 2 - frame.getWidth() / 2,
                SCREEN_SIZE.height / 2 - frame.getHeight() / 2);

        frame.setVisible(true);
    }


    private void addLayoutComponents() {

        add(myBoardComponent, BorderLayout.WEST);
        add(myNextPieceComponent, BorderLayout.EAST);
        add(myScoreComponent, BorderLayout.EAST);

    }

    private void addListeners() {
        // enable property change listeners for canvas
        myGameControls.addPropertyChangeListener(myBoardComponent);
        // enable property change listeners for toolbar
        myGameControls.addPropertyChangeListener(myNextPieceComponent);
    }
}
