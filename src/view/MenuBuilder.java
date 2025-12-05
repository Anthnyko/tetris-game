package view;

import edu.uw.tcss.model.PropertyChangeEnabledGameControls;
import util.AudioPlayer;

import java.awt.event.WindowEvent;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 * A utility class for constructing the menu bar used in the Tetris GUI.
 * This class provides static helper methods to build menus and menu items
 * for the application's main window.
 *
 * @author Anthony Co
 * @version v1.0
 */
public final class MenuBuilder {
    private MenuBuilder() {
        super();
    }

    /**
     * Creates and returns the main menu bar for the application.
     *
     * @param theFrame the JFrame to attach dialogs and actions to
     * @return a fully constructed JMenuBar with all menus and items
     */
    public static JMenuBar createMenuBar(final JFrame theFrame,
                                         final PropertyChangeEnabledGameControls theGameControls,
                                         final Timer theTimer) {
        final JMenuBar menuBar = new JMenuBar();
        menuBar.add(createFileMenu(theFrame, theGameControls, theTimer));
        menuBar.add(createPanicItem(theFrame, theGameControls));
        return menuBar;
    }

    private static JMenu createFileMenu(final JFrame theFrame,
                                        final PropertyChangeEnabledGameControls theGameControls,
                                        final Timer theTimer) {
        final JMenu fileMenu = new JMenu("File");
        fileMenu.add(createAboutItem(theFrame));
        fileMenu.add(createNewGameItem(theFrame, theGameControls, theTimer));
        fileMenu.add(createGameOverItem(theFrame, theGameControls));
        fileMenu.add(createExitItem(theFrame));
        return fileMenu;
    }

    private static JMenuItem createNewGameItem(final JFrame theFrame,
                                               final PropertyChangeEnabledGameControls
                                                       theGameControls,
                                               final Timer theTimer) {
        final JMenuItem newGameItem = new JMenuItem("New Game");
        newGameItem.addActionListener(e -> handleNewGame(theFrame, theGameControls, theTimer));
        return newGameItem;
    }

    private static JMenuItem createExitItem(final JFrame theFrame) {
        final JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e ->
            theFrame.dispatchEvent(new WindowEvent(theFrame, WindowEvent.WINDOW_CLOSING)));
        return exitItem;
    }

    private static JMenuItem createAboutItem(final JFrame theFrame) {
        final JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(theFrame,
                    """
                            UW Tacoma Tetris Project - Group 4
                            Group Members: Anthony, Chris, Luke, Marc-Ian
                            
                            -- Controls --
                            Left - Left arrow
                            Right - Right arrow
                            Down - Down arrow
                            Up/X - Rotate piece clockwise
                            Z - Rotate piece counterclockwise
                            Space - Drop piece
                            P - Pause game
                            """));
        return aboutItem;
    }

    private static JMenuItem createPanicItem(final JFrame theFrame,
                                             final PropertyChangeEnabledGameControls
                                                     theGameControls) {
        final JMenuItem panicModeToggle = new JCheckBoxMenuItem("Panic Mode");
        panicModeToggle.addActionListener(e ->
                theGameControls.setPanicModeEnabled(panicModeToggle.isSelected()));
        return panicModeToggle;
    }

    private static JMenuItem createGameOverItem(final JFrame theFrame,
                                                final PropertyChangeEnabledGameControls
                                                        theGameControls) {
        final JMenuItem gameOverItem = new JMenuItem("End Game");
        gameOverItem.addActionListener(e -> theGameControls.endGame());
        return gameOverItem;
    }

    private static void handleNewGame(final JFrame theFrame,
                                      final PropertyChangeEnabledGameControls theGameControls,
                                      final Timer theTimer) {
        JOptionPane.showMessageDialog(theFrame, "A New Game is Starting!");
        theGameControls.newGame();
        theTimer.stop();
        final int timerDelay = 1000;
        theTimer.setDelay(timerDelay); // reset to initial speed
        theTimer.start();

    }
}
