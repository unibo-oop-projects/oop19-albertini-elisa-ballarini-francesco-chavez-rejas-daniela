package gamemenu;

import javax.swing.JOptionPane;
import gamegraphics.ViewGame;
import playcontroller.PlayController;

public class GameOverMenuImpl implements GameOverMenu {
    final private PlayController playController;
    final private ViewGame viewGame;

    public GameOverMenuImpl(final PlayController playController, final ViewGame viewGame) {
        this.playController = playController;
        this.viewGame = viewGame;
    }

    @Override
    public void activate(final int score) {
        final String[] options = { "Quit to Main Menu", "Restart" };
        final int optionSelected = JOptionPane.showOptionDialog(viewGame.getMainPanel(),
                "Game Over\nYour Score is:" + score, "Game Over", JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, options, options[1]);

        if (optionSelected == 0 || optionSelected == -1) { // QUIT TO MAIN MENU
            this.playController.stop(); // stop the timer
            this.playController.backToMenu();
        } else if (optionSelected == 1) { // RESTART
            this.playController.restart();
        }
    }
}
