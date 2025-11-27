package view;

import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;

/**
 * @author Chris Chun
 * @version 1.1
 * <p>
 * This class is a simple JPanel container class for holding the
 * {@link ScoreComponent}
 * and the
 * {@link NextPieceComponent}.
 * </p>
 */
public class SidePanelComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * The Score Component is responsible for displaying the player's score.
     */
    private final ScoreComponent myScoreComponent;
    /**
     * The Next Piece Component is responsible for displaying the player's next
     * tetromino.
     */
    private final NextPieceComponent myNextPieceComponent;
    /**
     * The dimensions for the SidePanel that houses the NextPieceComponent
     * and ScoreComponent.
     */
    private final Dimension mySize =  TetrisSizes.SIDE_PANEL_SIZE;

    /**
     *
     * @param theGameControls game model context.
     */
    public SidePanelComponent(final PropertyChangeEnabledGameControls theGameControls) {
        super(new BorderLayout());
        myScoreComponent = new ScoreComponent(theGameControls);
        myNextPieceComponent = new NextPieceComponent(theGameControls);
        theGameControls.addPropertyChangeListener(myScoreComponent);
        setupLayout();
    }

    public NextPieceComponent getNextPieceComponent() {
        return myNextPieceComponent;
    }
    public  ScoreComponent getScoreComponent() {
        return myScoreComponent;
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
    }

    private  void setupLayout() {
        add(myNextPieceComponent, BorderLayout.NORTH);
        add(myScoreComponent, BorderLayout.SOUTH);
        setPreferredSize(mySize);
    }
}
