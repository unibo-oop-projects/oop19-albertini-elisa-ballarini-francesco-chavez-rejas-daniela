package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
//import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import controller.ControllerMainMenu;
import factories.EnumFactory;
import utility.Utils;

public class ViewMainMenuImpl extends JPanel implements ViewMainMenu {
	
	private static final long serialVersionUID = 1L;

//	private static final int BUTTON_TEXT_PLUS = 25;
	private static final int MINOR_BUTTON_TEXT_SIZE = 60;
//	private static final int BUTTON_RATIO_Y = 10;
//	private static final int BUTTON_RATIO_X = 5;
//	private static final int MINOR_BUTTON_RATIO_X = 6;
	private static final int HORIZONTAL_TITLE_RATIO = 10;
	private static final int UPPER_TITLE_SPACE_RATIO = 10;
	private static final int TITLE_HEIGHT_RATIO = 4;
	
	private ControllerMainMenu controller;

	public ViewMainMenuImpl(ControllerMainMenu controllerMainMenu) {
		this.controller = controllerMainMenu;
		UIManager.put("Button.select", Color.YELLOW);
        this.setLayout(new BorderLayout());
        final JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        this.add(center, BorderLayout.CENTER);
        final JLabel spaceForTitle = new JLabel();
//        spaceForTitle.setBorder(new EmptyBorder((mainGUI.getCurrentHeight() * 2) / BUTTON_RATIO_Y, 0, 0, 0));
        this.add(spaceForTitle, BorderLayout.NORTH);
        final JPanel centralButtons = new JPanel(new GridBagLayout());
        centralButtons.setOpaque(false);
        final JButton customPiece = new JButton("CUSTOM PIECE BUILDER");
        setBackgroundAndBorder(customPiece);
        customPiece.setFont(new Font(Font.MONOSPACED, Font.PLAIN, MINOR_BUTTON_TEXT_SIZE));
//        sandbox.setPreferredSize(
//                new Dimension(mainGUI.getCurrentWidth() / BUTTON_RATIO_X, mainGUI.getCurrentHeight() / BUTTON_RATIO_Y));
        customPiece.addActionListener(e -> {
        	System.out.println("Loading CUSTOM PIECE BUILDER...");
        	this.controller.changeController(EnumFactory.CustomPiece);

////            mainGUI.setView(new LoadingScreen());
//            SwingUtilities.invokeLater(() -> {
//            	System.out.println("I have to open a new view for this part");//TODO
////                desktop.setCurrentView(new CustomP(desktop));
//            	this.controller.changeController(EnumFactory.CustomPiece);
//            });
        });
//        sandbox.setToolTipText(ResourceLoader.loadString("main.tooltip.sandbox"));
        customPiece.setFocusPainted(false);
        final JButton play = new JButton("PLAY");
        setBackgroundAndBorder(play);
        play.setFont(new Font(Font.MONOSPACED, Font.PLAIN, MINOR_BUTTON_TEXT_SIZE));
//        play.setPreferredSize(
//                new Dimension(mainGUI.getCurrentWidth() / BUTTON_RATIO_X, mainGUI.getCurrentHeight() / BUTTON_RATIO_Y));
        play.addActionListener(e -> {
        	System.out.println("Loading PLAY...");
//            mainGUI.setView(new LoadingScreen());
            SwingUtilities.invokeLater(() -> {
            	this.controller.changeController(EnumFactory.Game);
            });
        });
//        play.setToolTipText(ResourceLoader.loadString("main.tooltip.levels"));
        play.setFocusPainted(false);
        final JButton demo = new JButton("DEMO");
        setBackgroundAndBorder(demo);
        final Dimension bottomCoupleDimension = new Dimension(40,40);
        demo.setPreferredSize(bottomCoupleDimension);
        demo.addActionListener(e -> {
//            desktop.close();
        });
        demo.setFocusPainted(false);
        demo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, MINOR_BUTTON_TEXT_SIZE - 10));
        final JButton settings = new JButton("SETTINGS");
        setBackgroundAndBorder(settings);
        settings.setPreferredSize(bottomCoupleDimension);
        settings.addActionListener(e -> {
            this.controller.changeController(EnumFactory.Settings);
        });
        settings.setFocusPainted(false);
        settings.setFont(new Font(Font.MONOSPACED, Font.PLAIN, MINOR_BUTTON_TEXT_SIZE - 10));
        final GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
//        c.insets = new Insets(desktop.getCurrentHeight() / (BUTTON_RATIO_Y * BUTTON_RATIO_Y), 0, 0, 0);
        c.anchor = GridBagConstraints.CENTER;
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.weightx = 0.5;
        c.weighty = 0.5;
        centralButtons.add(play, c);
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 2;
        c.weightx = 0.5;
        c.weighty = 0.5;
        centralButtons.add(customPiece, c);
        c.anchor = GridBagConstraints.EAST;
//        c.insets.set(c.insets.top, 0, 0, desktop.getCurrentHeight() / (BUTTON_RATIO_Y * BUTTON_RATIO_Y));
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        centralButtons.add(settings, c);
        c.anchor = GridBagConstraints.WEST;
//        c.insets.set(c.insets.top, desktop.getCurrentHeight() / (BUTTON_RATIO_Y * BUTTON_RATIO_Y), 0, 0);
        c.gridx = 1;
        c.gridy = 2;
        centralButtons.add(demo, c);
        center.add(centralButtons);
        final JPanel lowerPanel = new JPanel();
        lowerPanel.setOpaque(false);
        lowerPanel.setLayout(new BorderLayout());
        final JButton exit = new JButton("EXIT");
        exit.setFont(new Font(Font.SANS_SERIF, Font.ROMAN_BASELINE, 30));
        exit.addActionListener(e ->{
        	System.exit(0);
        });
//        final JLabel version = new JLabel(ResourceLoader.loadString("main.version"));
//        final JLabel author = new JLabel(ResourceLoader.loadString("main.author"));
//        version.setFont(
//                new Font(version.getFont().getFontName(), version.getFont().getStyle(), MenuSettings.getFontSize()));
//        author.setFont(
//                new Font(author.getFont().getFontName(), author.getFont().getStyle(), MenuSettings.getFontSize()));
        lowerPanel.add(exit, BorderLayout.EAST);
//        lowerPanel.add(author, BorderLayout.WEST);
        this.add(lowerPanel, BorderLayout.SOUTH);
    }
	
//	@Override
//    protected void paintComponent(final Graphics g) {
//        super.paintComponent(g);
//        int x = (this.desk.getCurrentHeight() - image.getIconWidth()) / 2;
//        int y = (this.desk.getCurrentHeight() - image.getIconHeight()) / 2;
//        g.drawImage(image.getImage(), x, y, this);
//    }

    @Override
    public void paintComponent(final Graphics g) {
    	    	
		Image img = new ImageIcon(this.getClass().getResource(Utils.getMediaPath() + "backgroundStartGUI1.jpg")).getImage();
		Image imgTitle = new ImageIcon(this.getClass().getResource(Utils.getMediaPath() + "TetrisLogo.png")).getImage();
		g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this);

		g.drawImage(imgTitle, this.getWidth() / HORIZONTAL_TITLE_RATIO, this.getHeight() / UPPER_TITLE_SPACE_RATIO,
				this.getWidth() * (HORIZONTAL_TITLE_RATIO - 2) / HORIZONTAL_TITLE_RATIO,
				this.getHeight() / TITLE_HEIGHT_RATIO, this);
	}


    private void setBackgroundAndBorder(final JButton button) {
        button.setBackground(Color.CYAN);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
        button.setForeground(Color.WHITE);
    }

	@Override
	public void backMainMenu() {
		// TODO Auto-generated method stub
		
	}

}
