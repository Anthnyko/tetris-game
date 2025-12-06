package edu.uw.tcss.app;


import java.awt.EventQueue;
import view.TetrisGui;

/**
 * A controlled environment to run the tetris game.
 * @author Chris Chun, Marc, Anthony
 * @version 1.1
 */
public final class SandBox {

    private SandBox() {
        super();
    }

    static void main(final String[] theArgs) {

        EventQueue.invokeLater(TetrisGui::launchGui);

    }

}
