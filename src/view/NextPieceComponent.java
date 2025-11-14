package view;

import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;

/**
 * <p>This Component is in charge of displaying the next testris pice to the player.<p/>
 * @author Chris Chun
 * @version  1.1
 */
public class NextPieceComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Model Content.
     */
    private final Dimension myDimension = TetrisSizes.NEXT_PIECE_DISP_SIZE;


    /**
     * Model Context.
     */
    private final PropertyChangeEnabledGameControls myGameControls;


    /**
     *
     * @param theControls the interface controls for the game.
     */
    public NextPieceComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGameControls = theControls;
        setupLayout();
    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {


    }

    /**
     * Set up this components' layout.
     */
    private void setupLayout() {
        setPreferredSize(myDimension);
        setBackground(Color.BLUE);

    }
}
