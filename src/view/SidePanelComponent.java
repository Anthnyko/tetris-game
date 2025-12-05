package view;

import static style.TetrisSizes.P10;
import static style.TetrisSizes.P5;


import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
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
public class SidePanelComponent extends JPanel {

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
    public SidePanelComponent(final PropertyChangeEnabledGameControls theGameControls,
                              final Timer theGameTimer) {
        super(new BorderLayout());
        myScoreComponent = new ScoreComponent(theGameControls, theGameTimer);
        myNextPieceComponent = new NextPieceComponent(theGameControls);
        theGameControls.addPropertyChangeListener(myScoreComponent);
        setupLayout();
    }

    /**
     * getter for top-level gui to attach game event listeners to.
     * @return reference to NextPieceComponent
     */
    public NextPieceComponent getNextPieceComponent() {
        return myNextPieceComponent;
    }


    private  void setupLayout() {

        // add padding the next piece component
        final JPanel nextPieceWrapper  = new JPanel(new BorderLayout());
        nextPieceWrapper.setBorder(new EmptyBorder(P10, P5, P5, P10));
        nextPieceWrapper.add(myNextPieceComponent, BorderLayout.CENTER);

        // add padding to score component
        final JPanel scoreWrapper  = new JPanel(new BorderLayout());
        scoreWrapper.setBorder(new EmptyBorder(P5, P5, P10, P10));

        scoreWrapper.add(myScoreComponent, BorderLayout.SOUTH);
        scoreWrapper.add(new InstructionsComponent(), BorderLayout.NORTH);

        add(nextPieceWrapper, BorderLayout.NORTH);
        add(scoreWrapper, BorderLayout.SOUTH);

        setPreferredSize(mySize);
    }
}
