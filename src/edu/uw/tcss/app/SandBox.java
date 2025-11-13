package edu.uw.tcss.app;

import edu.uw.tcss.model.TetrisGame;
import view.TetrisGui;

import java.awt.*;
import java.util.logging.Logger;


/**
 * A controlled environment to run the tetris game.
 * @author Chris Chun, Marc, Anthony
 * @version 1.1
 */
public final class SandBox {

    /**
     * Logger for the test class.
     */
    static final Logger LOGGER =
            Logger.getLogger(SandBox.class.getName());

    private SandBox() {
        super();
    }


    static void main(final String[] theArgs) {

        EventQueue.invokeLater(TetrisGui::startGame);
//        final TetrisGame game = new TetrisGame();
//        game.newGame();
//        LOGGER.info(game.toString());
//        game.step();
//        LOGGER.info(game.toString());
//        game.step();
//        LOGGER.info(game.toString());
//        game.step();
//        LOGGER.info(game.toString());
//        game.rotateCW();
//        LOGGER.info(game.toString());
//        game.rotateCW();
//        LOGGER.info(game.toString());
//        game.rotateCW();
//        LOGGER.info(game.toString());
//        game.rotateCW();
//        LOGGER.info(game.toString());
//        game.drop();
//        LOGGER.info(game.toString());

    }

}
