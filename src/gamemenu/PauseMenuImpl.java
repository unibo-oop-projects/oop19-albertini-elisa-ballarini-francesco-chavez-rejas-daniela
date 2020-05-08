package gamemenu;

import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import gamegraphics.ViewGame;
import playcontroller.PlayController;

public class PauseMenuImpl implements PauseMenu {
    final private PlayController playController;
    final private ViewGame viewGame;

    public PauseMenuImpl(final PlayController playController, final ViewGame viewGame) {
        this.playController = playController;
        this.viewGame = viewGame;
    }

    @Override
    public void activate() {
        this.playController.stop();

        final JCheckBox checkAudio = new JCheckBox("Mute Audio");
        if (!this.playController.getSound().isEnabled()) {
            checkAudio.doClick();
        }

        final JCheckBox checkProjection = new JCheckBox("Projection");
        if (this.playController.getProjection().isEnabled()) {
            checkProjection.doClick();
        }
        final Object[] options = { "Quit to Main Menu", "Resume", "Restart", checkAudio, checkProjection };
        final int optionSelected = JOptionPane.showOptionDialog(viewGame.getMainPanel(), "The Game is Paused", "Pause",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[1]);

        if (checkAudio.isSelected()) {
            this.playController.getSound().setEnable(false);
        } else {
            this.playController.getSound().setEnable(true);
        }

        if (checkProjection.isSelected()) {
            this.playController.getProjection().setEnable(true);
            this.viewGame.drawProjection(this.playController.getProjection().newProjection(),
                    this.playController.getProjection().getColor());
        } else {
            this.playController.getProjection().setEnable(false);
            viewGame.drawProjection(this.playController.getProjection().newProjection(),
                    this.playController.getProjection().getColor());
        }

        if (optionSelected == 0) { // QUIT TO MAIN MENU
            this.playController.stop(); // stop the timer
            this.playController.backToMenu();
        } else if (optionSelected == 1 || optionSelected == -1) { // RESUME (-1 is if the user closes the dialog using
                                                                  // the X button)
            this.playController.resume();
        } else if (optionSelected == 2) { // RESTART
            this.playController.restart();
        }
    }
}
