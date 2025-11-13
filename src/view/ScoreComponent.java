package view;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import javax.swing.JPanel;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * @author Chris Chun
 * @version 1.1
 */
public class ScoreComponent extends JPanel implements PropertyChangeListener {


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

    }


    @Override
    public void propertyChange(PropertyChangeEvent evt) {

    }
}
