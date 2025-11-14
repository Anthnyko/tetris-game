package view;

import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JPanel;
import style.TetrisSizes;

/**
 * The Tetris Game board.
 * @author Chris Chun
 * @version 1.1
 */
public class TetrisBoardComponent extends JPanel
        implements PropertyChangeListener {

    /**
     * Dimensions of tetris board.
     */
    private static final Dimension SIZE = TetrisSizes.BOARD_SIZE;

    /**
     * The Game Controls
     */
    private final PropertyChangeEnabledGameControls myGame;

    /**
     *
     * @param theControls interface for updating game state.
     */
    public TetrisBoardComponent(final PropertyChangeEnabledGameControls theControls) {
        super();
        myGame = theControls;
        setupLayout();
        bindKeyListeners();
    }


    private void setupLayout() {
        setPreferredSize(SIZE);
        setBackground(Color.CYAN);
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {

    }

    /**
     * Add key Listeners.
     */
    private void bindKeyListeners() {
        addKeyListener(new MyKeyAdapter());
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
                case KeyEvent.VK_SPACE -> myGame.drop();
                case KeyEvent.VK_P -> myGame.togglePause();
                default -> { }
            }
            repaint();  // Update display after any action
        }
    }
}
