package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
//import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
//import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import controller.ControllerLogin;
import login.LoginTypes;

import java.awt.Insets;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.awt.Component;
import javax.swing.Box;

public class ViewUserLoginImpl extends JPanel implements View {

	private static final long serialVersionUID = 1L;

//	private static final Color BACKGROUND_COLOR = Color.BLUE;
//	private static final Color LETTERS_COLOR= Color.WHITE;

	private final ControllerLogin controllerLogin;
	private JTextField usernameField;
	private JPasswordField passwordField;
	private Dimension frameDim;

	public ViewUserLoginImpl(ControllerLogin controllerLogin) {
		this.controllerLogin = controllerLogin;
	}

	@Override
	public void initView(Dimension frameDimension) {
		this.frameDim = frameDimension;
		
		setLayout(new BorderLayout(0, 0));

		final JPanel pCenter = new JPanel();
		pCenter.setBackground(Color.BLACK);
		add(pCenter, BorderLayout.CENTER);
		final GridBagLayout gbl_pCenter = new GridBagLayout();
		gbl_pCenter.columnWidths = new int[] { 0, 0, 0 };
		gbl_pCenter.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_pCenter.columnWeights = new double[] { 1.0, 1.0, Double.MIN_VALUE };
		gbl_pCenter.rowWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };// check
		pCenter.setLayout(gbl_pCenter);

		Component verticalGlue = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue = new GridBagConstraints();
		gbc_verticalGlue.insets = new Insets(0, 0, 5, 5);
		gbc_verticalGlue.gridx = 0;
		gbc_verticalGlue.gridy = 0;
		pCenter.add(verticalGlue, gbc_verticalGlue);

		final JLabel titleLabel = new JLabel("LOGIN EXISTING PLAYER");
		titleLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30));
		titleLabel.setForeground(Color.GREEN);
		final GridBagConstraints gbc_lblLoginExistingPlayer = new GridBagConstraints();
		gbc_lblLoginExistingPlayer.gridwidth = 2;
		gbc_lblLoginExistingPlayer.insets = new Insets(0, 0, 5, 0);
		gbc_lblLoginExistingPlayer.gridx = 0;
		gbc_lblLoginExistingPlayer.gridy = 1;
		pCenter.add(titleLabel, gbc_lblLoginExistingPlayer);

		final JLabel lblUsername = new JLabel("username:");
		this.colorsAndFontMinorLabel(lblUsername);
		final GridBagConstraints gbc_lblUsername = new GridBagConstraints();
		gbc_lblUsername.anchor = GridBagConstraints.EAST;
		gbc_lblUsername.insets = new Insets(0, 0, 5, 5);
		gbc_lblUsername.gridx = 0;
		gbc_lblUsername.gridy = 2;
		pCenter.add(lblUsername, gbc_lblUsername);

		this.usernameField = new JTextField();
		this.usernameField.setText("insert username");
		final GridBagConstraints gbc_txtInsertYourUsername = new GridBagConstraints();
		gbc_txtInsertYourUsername.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtInsertYourUsername.insets = new Insets(0, 0, 5, 0);
		gbc_txtInsertYourUsername.gridx = 1;
		gbc_txtInsertYourUsername.gridy = 2;
		pCenter.add(usernameField, gbc_txtInsertYourUsername);
		this.usernameField.setColumns(10);

		final JLabel lblPassword = new JLabel("password:");
		this.colorsAndFontMinorLabel(lblPassword);
		final GridBagConstraints gbc_lblPassword = new GridBagConstraints();
		gbc_lblPassword.anchor = GridBagConstraints.EAST;
		gbc_lblPassword.insets = new Insets(0, 0, 5, 5);
		gbc_lblPassword.gridx = 0;
		gbc_lblPassword.gridy = 3;
		pCenter.add(lblPassword, gbc_lblPassword);

		this.passwordField = new JPasswordField();
		this.passwordField.setText("insert password");
		final GridBagConstraints gbc_pwdInsertYourPassword = new GridBagConstraints();
		gbc_pwdInsertYourPassword.fill = GridBagConstraints.HORIZONTAL;
		gbc_pwdInsertYourPassword.insets = new Insets(0, 0, 5, 0);
		gbc_pwdInsertYourPassword.gridx = 1;
		gbc_pwdInsertYourPassword.gridy = 3;
		pCenter.add(passwordField, gbc_pwdInsertYourPassword);

		final JButton loginButton = new JButton("LOGIN");
		this.colorsAndFontButton(loginButton);
		loginButton.addActionListener(e -> this.checkLogin());
		final GridBagConstraints gbc_btnLogin = new GridBagConstraints();
		gbc_btnLogin.gridwidth = 2;
		gbc_btnLogin.insets = new Insets(0, 0, 5, 0);
		gbc_btnLogin.gridx = 0;
		gbc_btnLogin.gridy = 4;
		pCenter.add(loginButton, gbc_btnLogin);

		final JButton backButton = new JButton("BACK");
		this.colorsAndFontButton(backButton);
		backButton.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.GENERAL));
		final GridBagConstraints gbc_backButton = new GridBagConstraints();
		gbc_backButton.gridwidth = 2;
		gbc_backButton.insets = new Insets(0, 0, 5, 0);
		gbc_backButton.gridx = 0;
		gbc_backButton.gridy = 5;
		pCenter.add(backButton, gbc_backButton);

		final JButton menuButton = new JButton("MENU");
		this.colorsAndFontButton(menuButton);
		menuButton.addActionListener(e -> this.backMainMenu());
		final GridBagConstraints gbc_menuButton = new GridBagConstraints();
		gbc_menuButton.gridwidth = 2;
		gbc_menuButton.insets = new Insets(0, 0, 5, 0);
		gbc_menuButton.gridx = 0;
		gbc_menuButton.gridy = 6;
		pCenter.add(menuButton, gbc_menuButton);

		Component verticalGlue_1 = Box.createVerticalGlue();
		GridBagConstraints gbc_verticalGlue_1 = new GridBagConstraints();
		gbc_verticalGlue_1.insets = new Insets(0, 0, 0, 5);
		gbc_verticalGlue_1.gridx = 0;
		gbc_verticalGlue_1.gridy = 7;
		pCenter.add(verticalGlue_1, gbc_verticalGlue_1);

		Component verticalStrut = Box.createVerticalStrut(this.frameDim.height / 5);
		add(verticalStrut, BorderLayout.NORTH);

		Component verticalStrut_1 = Box.createVerticalStrut(this.frameDim.height / 5);
		add(verticalStrut_1, BorderLayout.SOUTH);

		Component horizontalStrut = Box.createHorizontalStrut(this.frameDim.width / 20);
		add(horizontalStrut, BorderLayout.WEST);

		Component horizontalStrut_1 = Box.createHorizontalStrut(this.frameDim.width / 20);
		add(horizontalStrut_1, BorderLayout.EAST);
	}

	private void checkLogin() {
		if (this.usernameField.getText().isBlank() || this.passwordField.getPassword().length == 0) {
			JOptionPane.showMessageDialog(this, "All fields have to be fill", "Fill", JOptionPane.ERROR_MESSAGE);
		} else {
			byte[] temp = new String(this.passwordField.getPassword()).getBytes(StandardCharsets.UTF_8);
			this.controllerLogin.tryLog(this.usernameField.getText(), Base64.getEncoder().encodeToString(temp));
			this.isPlayerLog();
		}
	}

	private void isPlayerLog() {
		if (this.controllerLogin.getPlayer().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Incorrect username or password.", "Try again.",
					JOptionPane.ERROR_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(this, "Successfull log!", "Log in", JOptionPane.INFORMATION_MESSAGE);
			this.controllerLogin.backToMenu();
		}
	}

	private void backMainMenu() {
		if (this.controllerLogin.getPlayer().isEmpty()) {
			int choice = JOptionPane.showConfirmDialog(null, "Come back to main menu?\n" + "You have not logged yet.",
					"Main Menu", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if (choice == 0) {
				this.controllerLogin.backToMenu();
			}
		} else {
			this.controllerLogin.backToMenu();
		}
	}

	@Override
	public JPanel getMainPanel() {
		return this;
	}

	private void colorsAndFontButton(final JComponent component) {
		final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30);
		component.setBackground(Color.GREEN);
		component.setForeground(Color.BLACK);
		component.setFont(tempFont);
	}

	private void colorsAndFontMinorLabel(final JLabel component) {
		final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 40);
		component.setBackground(Color.BLACK);
		component.setForeground(Color.GREEN);
		component.setFont(tempFont);
	}

	@Override
	public void paintComponent(final Graphics g) {

		final Image background = (new ImageIcon(ClassLoader.getSystemResource("backgroundLogin.jpg"))).getImage();
		g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);

	}

}
