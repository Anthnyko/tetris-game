package view;

import static style.Font.F14;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import style.TetrisSizes;

/**
 * A panel responsible for displaying the keyboard controls and instructions for the game.
 * @author chris chun
 * @version 1.1
 */
public class InstructionsComponent extends JPanel {

    /** The size of the instructions panel (just a recommended height). */
    private static final Dimension PREFERRED_SIZE = new Dimension(
            TetrisSizes.SIDE_PANEL_SIZE.width,
            200); // Set a reasonable fixed height

    /**
     * Grid layout for instructions.
     */
    private static final GridLayout GRID_LAYOUT = new GridLayout(0, 2, 5, 5);

    /**
     * Constructs the instructions component.
     */
    public InstructionsComponent() {
        super();
        setUpLayout();
        addInstructions();
    }

    /**
     * Sets up the panel's layout and styling.
     */
    private void setUpLayout() {
        // Set up the panel with a grid layout for two columns: action and key
        setLayout(GRID_LAYOUT); // Rows, 2 columns, horizontal gap, vertical gap
        setPreferredSize(PREFERRED_SIZE);
        setOpaque(true);
        setBackground(Color.DARK_GRAY.darker());
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.WHITE, 1),
                "Controls",
                0,
                0,
                new Font(Font.SANS_SERIF, Font.BOLD, F14),
                Color.WHITE)
        );
    }

    /**
     * Adds the key binding instructions to the panel.
     */
    private void addInstructions() {
        // Font and Color for better contrast
        final Font labelFont = new Font(Font.MONOSPACED, Font.BOLD, 12);
        final Color textColor = Color.LIGHT_GRAY;

        addInstructionRow("Move Left", "LEFT Arrow", labelFont, textColor);
        addInstructionRow("Move Right", "RIGHT Arrow", labelFont, textColor);
        addInstructionRow("Soft Drop", "DOWN Arrow", labelFont, textColor);
        addInstructionRow("Hard Drop", "SPACE", labelFont, textColor);
        addInstructionRow("Rotate CW", "UP / X", labelFont, textColor);
        addInstructionRow("Rotate CCW", "Z", labelFont, textColor);
        addInstructionRow("Pause/Resume", "P", labelFont, textColor);
        addInstructionRow("Mute",  "M", labelFont, textColor);
    }

    /**
     * Helper method to create and add a single instruction row (Action and Key).
     * @param theAction The description of the action.
     * @param theKey The key or keys used for the action.
     * @param theFont The font to use.
     * @param theColor The text color to use.
     */
    private void addInstructionRow(final String theAction, final String theKey,
                                   final Font theFont, final Color theColor) {

        // Label for the Action
        final JLabel actionLabel = new JLabel(theAction);
        actionLabel.setFont(theFont);
        actionLabel.setForeground(theColor);
        actionLabel.setHorizontalAlignment(SwingConstants.LEFT);
        add(actionLabel);

        // Label for the Key
        final JLabel keyLabel = new JLabel(theKey);
        keyLabel.setFont(theFont);
        keyLabel.setForeground(theColor);
        keyLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        add(keyLabel);
    }
}