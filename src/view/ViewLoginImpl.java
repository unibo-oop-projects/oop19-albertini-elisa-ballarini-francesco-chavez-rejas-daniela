package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import controller.ControllerLogin;
import login.LoginTypes;
import javax.swing.Box;
import java.awt.Component;

public class ViewLoginImpl extends JPanel implements View {

	private static final long serialVersionUID = 1L;

	private static final Color BACKGROUND_COLOR = Color.GREEN;
	private static final Color LETTERS_COLOR = Color.BLACK;

	private final ControllerLogin controllerLogin;

	private Dimension frameDim;

	public ViewLoginImpl(ControllerLogin controllerLogin) {
		this.controllerLogin = controllerLogin;
	}

	@Override
	public void initView(final Dimension frameDimension) {
		this.frameDim = frameDimension;

		setLayout(new BorderLayout(0, 0));

		final JPanel pCenter = new JPanel();
		pCenter.setBackground(Color.BLACK);
		add(pCenter, BorderLayout.CENTER);
		final GridBagLayout gbl_pCenter = new GridBagLayout();
		gbl_pCenter.columnWidths = new int[] { 0, 0 };
		gbl_pCenter.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_pCenter.columnWeights = new double[] { 1.0, Double.MIN_VALUE };
		gbl_pCenter.rowWeights = new double[] { 0.0, 1.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		pCenter.setLayout(gbl_pCenter);

		final Component verticalGlue = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue = new GridBagConstraints();
		gbc_verticalGlue.insets = new Insets(0, 0, 5, 0);
		gbc_verticalGlue.gridx = 0;
		gbc_verticalGlue.gridy = 1;
		pCenter.add(verticalGlue, gbc_verticalGlue);

		final JLabel title = new JLabel("CHOOSE LOGIN", SwingConstants.CENTER);
		title.setFont(new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height/20));
		title.setForeground(BACKGROUND_COLOR);
		final GridBagConstraints gbc_title = new GridBagConstraints();
		gbc_title.fill = GridBagConstraints.HORIZONTAL;
		gbc_title.insets = new Insets(0, 0, 5, 0);
		gbc_title.gridx = 0;
		gbc_title.gridy = 2;
		pCenter.add(title, gbc_title);

		final Component verticalGlue_2 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_2 = new GridBagConstraints();
		gbc_verticalGlue_2.insets = new Insets(0, 0, 5, 0);
		gbc_verticalGlue_2.gridx = 0;
		gbc_verticalGlue_2.gridy = 3;
		pCenter.add(verticalGlue_2, gbc_verticalGlue_2);

		final JButton btnExistingPlayer = new JButton("Existing player");
		this.colorsAndFontButton(btnExistingPlayer);
		btnExistingPlayer.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.OLD));
		final GridBagConstraints gbc_btnExistingPlayer = new GridBagConstraints();
		gbc_btnExistingPlayer.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnExistingPlayer.insets = new Insets(0, 0, 5, 0);
		gbc_btnExistingPlayer.gridx = 0;
		gbc_btnExistingPlayer.gridy = 4;
		pCenter.add(btnExistingPlayer, gbc_btnExistingPlayer);

		final JButton btnNewPlayer = new JButton("New player");
		this.colorsAndFontButton(btnNewPlayer);
		btnNewPlayer.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.NEW));
		final GridBagConstraints gbc_btnNewPlayer = new GridBagConstraints();
		gbc_btnNewPlayer.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnNewPlayer.insets = new Insets(0, 0, 5, 0);
		gbc_btnNewPlayer.gridx = 0;
		gbc_btnNewPlayer.gridy = 5;
		pCenter.add(btnNewPlayer, gbc_btnNewPlayer);

		final Component verticalStrut = Box.createVerticalStrut((int) this.frameDim.getHeight() / 15);
		final GridBagConstraints gbc_verticalStrut = new GridBagConstraints();
		gbc_verticalStrut.insets = new Insets(0, 0, 5, 0);
		gbc_verticalStrut.gridx = 0;
		gbc_verticalStrut.gridy = 6;
		pCenter.add(verticalStrut, gbc_verticalStrut);

		final JButton btnMenu = new JButton("Menu");
		this.colorsAndFontButton(btnMenu);
		btnMenu.addActionListener(e -> this.controllerLogin.backToMenu());
		final GridBagConstraints gbc_btnMenu = new GridBagConstraints();
		gbc_btnMenu.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnMenu.insets = new Insets(0, 0, 5, 0);
		gbc_btnMenu.gridx = 0;
		gbc_btnMenu.gridy = 7;
		pCenter.add(btnMenu, gbc_btnMenu);

		final Component verticalGlue_1 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_1 = new GridBagConstraints();
		gbc_verticalGlue_1.gridx = 0;
		gbc_verticalGlue_1.gridy = 8;
		pCenter.add(verticalGlue_1, gbc_verticalGlue_1);

		final Component structEast = Box.createHorizontalStrut(this.frameDim.width / 3);
		add(structEast, BorderLayout.EAST);

		final Component structWest = Box.createHorizontalStrut(this.frameDim.width / 3);
		add(structWest, BorderLayout.WEST);

		final Component structNorth = Box.createVerticalStrut(this.frameDim.height/ 5);
		add(structNorth, BorderLayout.NORTH);

		final Component structSouth = Box.createVerticalStrut(this.frameDim.height / 5);
		add(structSouth, BorderLayout.SOUTH);
	}

	private void colorsAndFontButton(final JButton component) {
		final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height/30);
		component.setBackground(BACKGROUND_COLOR);
		component.setForeground(LETTERS_COLOR);
		component.setFont(tempFont);
	}

	@Override
	public JPanel getMainPanel() {
		return this;
	}

	@Override
	public void paintComponent(final Graphics g) {

		final Image background = (new ImageIcon(ClassLoader.getSystemResource("backgroundLogin.jpg"))).getImage();
		g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);

	}

}
