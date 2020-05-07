package gamegraphics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Map;
import java.util.Set;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import pair.Pair;
import playcontroller.PlayController;
import sound.Sound;

public class ViewGameImpl extends JPanel implements ViewGame {
    private static final long serialVersionUID = -3718466613697295844L;

    private TetrisPanel tetrisPanel;
    private BoxPanel preview;
    private BoxPanel holdbox;
    private JLabel score;
    final private PlayController playController;
    final private Sound sound;

    public ViewGameImpl(final PlayController playController, final Sound sound) {
        this.playController = playController;
        this.sound = sound;

        /*
         * //TODO: Remove this comment
         * 
         * //For Testing Only //Creates the main frame that will contain the game grid
         * and the sidebar using BorderLayout final JFrame frame = new
         * JFrame("Tetris2020"); frame.setLayout(new BorderLayout(0,0));
         * //frame.getMainPanel().setBorder(new TitledBorder("BorderLayout"));
         * frame.add(this,BorderLayout.CENTER);
         * frame.setSize(screenHeight-(screenHeight/6),screenHeight);
         * frame.setResizable(false); frame.setVisible(true);
         */
    }

    @Override
    public void pauseMenu() {
        this.playController.stop();

        final JCheckBox checkAudio = new JCheckBox("Mute Audio");
        if (!this.sound.isEnabled()) {
            checkAudio.doClick();
        }

        final JCheckBox checkProjection = new JCheckBox("Projection");
        if (this.playController.getProjection().isEnabled()) {
            checkProjection.doClick();
        }
        final Object[] options = { "Quit to Main Menu", "Resume", "Restart", checkAudio, checkProjection };
        final int optionSelected = JOptionPane.showOptionDialog(this, "The Game is Paused", "Pause",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[1]);

        if (checkAudio.isSelected()) {
            this.sound.setEnable(false);
        } else {
            this.sound.setEnable(true);
        }

        if (checkProjection.isSelected()) {
            this.playController.getProjection().setEnable(true);
            this.drawProjection(this.playController.getProjection().newProjection(),
                    this.playController.getProjection().getColor());
        } else {
            this.playController.getProjection().setEnable(false);
            this.drawProjection(this.playController.getProjection().newProjection(),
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

    @Override
    public void gameOverMenu(final int score) {
        final String[] options = { "Quit to Main Menu", "Restart" };
        final int optionSelected = JOptionPane.showOptionDialog(this, "Game Over\nYour Score is:" + score, "Game Over",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[1]);

        if (optionSelected == 0 || optionSelected == -1) { // QUIT TO MAIN MENU
            this.playController.stop(); // stop the timer
            this.playController.backToMenu();
        } else if (optionSelected == 1) { // RESTART
            this.playController.restart();
        }
    }

    @Override
    public void setScore(final int score) {
        this.score.setText("Score: " + score);
    }

    @Override
    public void drawPiece(final Set<Pair<Integer, Integer>> piece, final Color color) {
        this.tetrisPanel.getLogics().setPiece(piece);
        this.tetrisPanel.getLogics().setColor(color);

        this.tetrisPanel.repaint();
    }

    @Override
    public void drawProjection(final Set<Pair<Integer, Integer>> piece, final Color color) {
        this.tetrisPanel.getLogics().setProjection(piece);
        this.tetrisPanel.getLogics().setProjectionColor(color);

        this.tetrisPanel.repaint();
    }

    @Override
    public void drawBoard(final Map<Pair<Integer, Integer>, Color> board) {
        this.tetrisPanel.getLogics().setBoard(board);

        this.tetrisPanel.repaint();
    }

    @Override
    public void drawHoldbox(final Set<Pair<Integer, Integer>> piece, final Color color) {
        this.holdbox.getLogics().setPiece(piece);
        this.holdbox.getLogics().setColor(color);

        this.holdbox.repaint();
    }

    @Override
    public void drawPreview(final Set<Pair<Integer, Integer>> piece, final Color color) {
        System.out.println("CHIAMATA");
        this.preview.getLogics().setPiece(piece);
        this.preview.getLogics().setColor(color);

        this.preview.repaint();
    }

    @Override
    public TetrisPanel getTetrisPanel() {
        return this.tetrisPanel;
    }

    @Override
    public BoxPanel getHoldbox() {
        return this.holdbox;
    }

    @Override
    public BoxPanel getPreview() {
        return this.preview;
    }

    @Override
    public JPanel getMainPanel() {
        return this;
    }

    @Override
    public void initView(final Dimension frameDimension) {
        final Dimension viewDimension = frameDimension;

        // Gets the monitor's height and width, in order to have the same size across
        // all monitors
        // final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        final Dimension screenSize = viewDimension;
        final int screenHeight = screenSize.height; // screenHeight is 4/5 of the real Height in order to prevent the
                                                    // game from being obscured by the application bar
        // final int screenWidth = screenSize.width;

        // Creates the Panel of the main grid
        this.tetrisPanel = new TetrisPanel(screenHeight / 2, screenHeight, 20, 10); // width, height, rows, columns
        this.tetrisPanel.setPreferredSize(new Dimension(screenHeight / 2, screenHeight));

        // Creates the Panel that will contain all the sidebar's elements
        final JPanel sidebar = new JPanel();
        sidebar.setLayout(new FlowLayout(FlowLayout.CENTER, 0, screenHeight / 15)); // screenHeight/15 is the vertical
                                                                                    // span between components in the
                                                                                    // sidebar
        sidebar.setPreferredSize(new Dimension(screenHeight / 3, screenHeight));

        // Creates the Panel for the preview box
        this.preview = new BoxPanel(screenHeight / 4, screenHeight / 4, 4, 4); // width, height, rows, columns
        this.preview.setPreferredSize(new Dimension(screenHeight / 4, screenHeight / 4));
        // preview.setBorder(new TitledBorder("Next Piece"));
        sidebar.add(this.preview);

        // Creates the Panel for the holdbox
        this.holdbox = new BoxPanel(screenHeight / 4, screenHeight / 4, 4, 4); // width, height, rows, columns
        this.holdbox.setPreferredSize(new Dimension(screenHeight / 4, screenHeight / 4));
        // holdbox.setBorder(new TitledBorder("HoldBox"));
        sidebar.add(this.holdbox);

        // Creates the Label for the score
        this.score = new JLabel("Score:", JLabel.LEFT);
        this.score.setPreferredSize(new Dimension(screenHeight / 4, screenHeight / 8));
        this.score.setFont(new Font("Verdana", Font.BOLD, 24));
        sidebar.add(this.score);
//		//Creates the main buttons (Pause, Restart, Quit)
//		sidebar.add(new JButton("PAUSE"));
//		sidebar.add(new JButton("RESTART"));
//		sidebar.add(new JButton("BACK TO MENU"));

        // The View is the Panel that will contain both the main grid and the sidebar
        this.setLayout(new BorderLayout(0, 0));
        this.add(this.tetrisPanel, BorderLayout.CENTER);
        this.add(sidebar, BorderLayout.EAST);

        this.setFocusable(true);
        this.requestFocusInWindow();

        this.addKeyListener(/* keyListener */this.playController.getControls());
    }
}
