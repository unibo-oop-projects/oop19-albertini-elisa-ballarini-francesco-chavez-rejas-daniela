package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import controller.ControllerLogin;
import login.LoginTypes;

import javax.swing.BoxLayout;
import java.awt.Insets;

public class ViewUserLoginImpl extends JPanel implements ViewUserLogin{
	
	private static final long serialVersionUID = 1L;
	private static final Color BACKGROUND_COLOR = Color.BLUE;
	private static final Color LETTERS_COLOR= Color.WHITE;
	
	private final ControllerLogin controllerLogin;
	private JTextField usernameField;
	private JPasswordField passwordField;

	public ViewUserLoginImpl(ControllerLogin controllerLogin) {
		this.controllerLogin = controllerLogin;
		setLayout(new BorderLayout(0, 0));
		
		JPanel pSouth = new JPanel();
		add(pSouth, BorderLayout.SOUTH);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[]{95, 0, 0};
		gbl_panel.rowHeights = new int[]{0, 0};
		gbl_panel.columnWeights = new double[]{1.0, 1.0, Double.MIN_VALUE};
		gbl_panel.rowWeights = new double[]{1.0};// Double.MIN_VALUE};
		pSouth.setLayout(gbl_panel);
		
		JButton backButton = new JButton("BACK");
		backButton.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.GENERAL));
		GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
		gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
		gbc_btnNewButton.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnNewButton.gridx = 0;
		gbc_btnNewButton.gridy = 0;
		pSouth.add(backButton, gbc_btnNewButton);
		
		JButton menuButton = new JButton("MENU");
		menuButton.addActionListener(e -> this.backMainMenu());
		GridBagConstraints gbc_btnNewButton_1 = new GridBagConstraints();
		gbc_btnNewButton_1.insets = new Insets(0, 0, 5, 0);
		gbc_btnNewButton_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnNewButton_1.gridx = 1;
		gbc_btnNewButton_1.gridy = 0;
		pSouth.add(menuButton, gbc_btnNewButton_1);
		
		JLabel label = new JLabel("New label");
		GridBagConstraints gbc_label = new GridBagConstraints();
		gbc_label.insets = new Insets(0, 0, 0, 5);
		gbc_label.gridx = 0;
		gbc_label.gridy = 1;
		pSouth.add(label, gbc_label);
		
		JPanel pCenter = new JPanel();
		add(pCenter, BorderLayout.CENTER);
		GridBagLayout gbl_pCenter = new GridBagLayout();
		gbl_pCenter.columnWidths = new int[]{0, 0, 0, 0};
		gbl_pCenter.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0};
		gbl_pCenter.columnWeights = new double[]{1.0, 1.0, 1.0, Double.MIN_VALUE};
		gbl_pCenter.rowWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};//check
		pCenter.setLayout(gbl_pCenter);
		
		JLabel lblNewLabel = new JLabel("space label");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel.gridx = 1;
		gbc_lblNewLabel.gridy = 0;
		pCenter.add(lblNewLabel, gbc_lblNewLabel);
		
		JLabel lblLoginExistingPlayer = new JLabel("login existing player");
		GridBagConstraints gbc_lblLoginExistingPlayer = new GridBagConstraints();
		gbc_lblLoginExistingPlayer.gridwidth = 3;
		gbc_lblLoginExistingPlayer.insets = new Insets(0, 0, 5, 0);
		gbc_lblLoginExistingPlayer.gridx = 0;
		gbc_lblLoginExistingPlayer.gridy = 1;
		pCenter.add(lblLoginExistingPlayer, gbc_lblLoginExistingPlayer);
		
		JLabel lblUsername = new JLabel("username:");
		GridBagConstraints gbc_lblUsername = new GridBagConstraints();
		gbc_lblUsername.anchor = GridBagConstraints.EAST;
		gbc_lblUsername.insets = new Insets(0, 0, 5, 5);
		gbc_lblUsername.gridx = 0;
		gbc_lblUsername.gridy = 2;
		pCenter.add(lblUsername, gbc_lblUsername);
		
		usernameField = new JTextField();
		usernameField.setText("insert your username");
		GridBagConstraints gbc_txtInsertYourUsername = new GridBagConstraints();
		gbc_txtInsertYourUsername.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtInsertYourUsername.insets = new Insets(0, 0, 5, 5);
		gbc_txtInsertYourUsername.gridx = 1;
		gbc_txtInsertYourUsername.gridy = 2;
		pCenter.add(usernameField, gbc_txtInsertYourUsername);
		usernameField.setColumns(10);
		
		JLabel lblLateralSpace = new JLabel("lateral space");
		GridBagConstraints gbc_lblLateralSpace = new GridBagConstraints();
		gbc_lblLateralSpace.insets = new Insets(0, 0, 5, 0);
		gbc_lblLateralSpace.gridx = 2;
		gbc_lblLateralSpace.gridy = 2;
		pCenter.add(lblLateralSpace, gbc_lblLateralSpace);
		
		JLabel lblPassword = new JLabel("password:");
		GridBagConstraints gbc_lblPassword = new GridBagConstraints();
		gbc_lblPassword.anchor = GridBagConstraints.EAST;
		gbc_lblPassword.insets = new Insets(0, 0, 5, 5);
		gbc_lblPassword.gridx = 0;
		gbc_lblPassword.gridy = 3;
		pCenter.add(lblPassword, gbc_lblPassword);
		
		passwordField = new JPasswordField();
		passwordField.setText("insert your password");
		GridBagConstraints gbc_pwdInsertYourPassword = new GridBagConstraints();
		gbc_pwdInsertYourPassword.fill = GridBagConstraints.HORIZONTAL;
		gbc_pwdInsertYourPassword.insets = new Insets(0, 0, 5, 5);
		gbc_pwdInsertYourPassword.gridx = 1;
		gbc_pwdInsertYourPassword.gridy = 3;
		pCenter.add(passwordField, gbc_pwdInsertYourPassword);
		
		JButton loginButton = new JButton("login");
		loginButton.addActionListener(e -> this.checkLogin());
		GridBagConstraints gbc_btnLogin = new GridBagConstraints();
		gbc_btnLogin.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnLogin.insets = new Insets(0, 0, 5, 5);
		gbc_btnLogin.gridx = 1;
		gbc_btnLogin.gridy = 4;
		pCenter.add(loginButton, gbc_btnLogin);
		
		JLabel lblSpaceLabel_1 = new JLabel("space label");
		GridBagConstraints gbc_lblSpaceLabel_1 = new GridBagConstraints();
		gbc_lblSpaceLabel_1.insets = new Insets(0, 0, 0, 5);
		gbc_lblSpaceLabel_1.gridx = 1;
		gbc_lblSpaceLabel_1.gridy = 5;
		pCenter.add(lblSpaceLabel_1, gbc_lblSpaceLabel_1);
		
//		this.setBackground(BACKGROUND_COLOR);
//		setLayout(new BorderLayout());
//		final JPanel pCenter = new JPanel();
//		pCenter.setOpaque(false);
//		pCenter.setLayout(new GridBagLayout());
//		final JLabel title = new JLabel("INSERT CREDENTIALS");
//		title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30)); //TODO resize based on frame dimension
//		title.setOpaque(true);
//		this.setColors(title);
//		final JLabel userLabel = new JLabel("Username:");
//		userLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15)); //TODO resize based on frame dimension
//		this.setColors(userLabel);
//		final JLabel passwordLabel = new JLabel("Password:");
//		passwordLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15)); //TODO resize based on frame dimension
//		this.setColors(passwordLabel);
//		final JTextField userField = new JTextField("Insert here your username");
//		final JPasswordField passwordField = new JPasswordField("Insert here your password"); //TODO set the restrictions
//		
//		final GridBagConstraints constraintsC = new GridBagConstraints();
////		constraintsC.anchor = GridBagConstraints.CENTER;
////		constraintsC.fill = GridBagConstraints.BOTH;
////		constraintsC.insets = new Insets(0, 0, 0, 5);
//		constraintsC.gridx = 0;
//		constraintsC.gridy = 0;
//		constraintsC.gridwidth = 2;
////        constraintsC.weightx = 0.5;
////        constraintsC.weighty = 0.5;
//		pCenter.add(title, constraintsC);
//		constraintsC.anchor = GridBagConstraints.WEST;
//		constraintsC.gridy++;
//		pCenter.add(userLabel,constraintsC);
//		constraintsC.anchor = GridBagConstraints.CENTER;
////		constraintsC.anchor = GridBagConstraints.RELATIVE;
//		constraintsC.gridx++;
//		pCenter.add(userField,constraintsC);
//		constraintsC.anchor = GridBagConstraints.WEST;
//		constraintsC.gridy++;
//		constraintsC.gridx = 0;
//		pCenter.add(passwordLabel, constraintsC);
//		constraintsC.anchor = GridBagConstraints.CENTER;
//        constraintsC.gridx++;
//        pCenter.add(passwordField,constraintsC);
////		pCenter.add(userFiled,constraintsC );
////		constraintsC.gridy++;
////		constraintsC.gridx = 0;
////		pCenter.add(passwordLabel, constraintsC);
////		constraintsC.gridx++;
////		constraintsC.anchor = GridBagConstraints.CENTER;
//
////		pCenter.add(passwordField, constraintsC);
//		
//		final JPanel pSouth = new JPanel();
//		pSouth.setOpaque(false);
//		final JButton backButton = new JButton("back");
//		backButton.addActionListener(e -> this.backMainMenu());
//		final JButton logButton = new JButton("Log");
//		logButton.addActionListener(e -> this.controllerLogin.tryLog(userField.getText(),passwordField.getPassword()));
//		final GridBagConstraints constraintsS = new GridBagConstraints();
//		constraintsS.anchor = GridBagConstraints.CENTER;
//		constraintsS.fill = GridBagConstraints.BOTH;
//		constraintsS.gridx = 0;
//		constraintsS.gridy = 0;
//		pSouth.add(backButton,constraintsS);
//		constraintsS.gridx++;
//		pSouth.add(logButton, constraintsS);
//		
//		this.add(pCenter, BorderLayout.CENTER);
//		this.add(pSouth, BorderLayout.SOUTH);
	}

	private void checkLogin() {
		if(this.usernameField.getText().isBlank() || this.passwordField.getPassword().length == 0) {
			JOptionPane.showMessageDialog(this, "All fields have to be fill", "Fill", JOptionPane.ERROR_MESSAGE);
		}else {
			this.controllerLogin.tryLog(this.usernameField.getText(), this.passwordField.getPassword().toString());
//			this.isPlayerLog();
		}
	}
	
	private void isPlayerLog() {
		if(this.controllerLogin.getPlayer().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Incorrect username or password.", "Try again.", JOptionPane.ERROR_MESSAGE);
		}else {
			JOptionPane.showMessageDialog(this, "Successfull log!", "Log in", JOptionPane.INFORMATION_MESSAGE);
			this.controllerLogin.backToMainMenu();
		}
	}
	

	@Override
	public void succesfullLogin() {
		JOptionPane.showMessageDialog(this, "Successfull log!", "Log in", JOptionPane.INFORMATION_MESSAGE);
		this.backMainMenu();
	}

	@Override
	public void wrongCredentials() {
		JOptionPane.showMessageDialog(this, "Incorrect username or password.", "Try again.", JOptionPane.ERROR_MESSAGE);		
	}

	@Override
	public void backMainMenu() {
		if(this.controllerLogin.getPlayer().isEmpty()) {
			int choice = JOptionPane.showConfirmDialog(null, "Come back to main menu?\n"+"You have not logged yet.", "Main Menu", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if(choice == 0) {
				this.controllerLogin.backToMainMenu();
			}
		}else {
			this.controllerLogin.backToMainMenu();
		}
	}
	
	private void setColors(JComponent component) {
		component.setBackground(BACKGROUND_COLOR);
		component.setForeground(LETTERS_COLOR);
	}

}
