package view;

import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;

/**<p>This tetris component is in charge of displaying the score to the player.</p>
 * @author Chris Chun
 * @version 1.1
 */
public class ScoreComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Dimensions of tetris board.
     */
    private final Dimension mySize = TetrisSizes.SCORE_DISP_SIZE;


    /**
     * The Game controls that houses the back end logic for the tetris game.
     */
    private final PropertyChangeEnabledGameControls myGameControls;

    /**
     *
     * @param theControls prop change enabled controls
     */
    public ScoreComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGameControls = theControls;
        setupLayout();
    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {

    }

    private void setupLayout() {
        // Set up the score component layout here ...
        setPreferredSize(mySize);
        setBackground(Color.GREEN);
    }
}
