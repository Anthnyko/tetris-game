package view;

import edu.uw.tcss.model.GameControls;
import edu.uw.tcss.model.PropertyChangeEnabledGameControls;

import javax.swing.JPanel;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TetrisBoardComponent extends JPanel implements PropertyChangeListener {
    /**
     * Dimensions of tetris board.
     */
    private static final Dimension SIZE = new Dimension(400, 800);

    /**
     * The Game Controls
     */
    private final PropertyChangeEnabledGameControls myGameControls;

    /**
     *
     * @param theControls interface for updating game state.
     */
    public TetrisBoardComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGameControls = theControls;
        setUpComponent();
    }

    private void setUpComponent() {
        setPreferredSize(SIZE);
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {

    }
}
