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

public class ViewUserLoginImpl extends JPanel implements ViewUserLogin{
	
	private static final long serialVersionUID = 1L;
	private static final Color BACKGROUND_COLOR = Color.BLUE;
	private static final Color LETTERS_COLOR= Color.WHITE;
	
	private final ControllerLogin controllerLogin;

	public ViewUserLoginImpl(ControllerLogin controllerLogin) {
		this.controllerLogin = controllerLogin;
		this.setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		final JPanel pCenter = new JPanel();
		pCenter.setOpaque(false);
		pCenter.setLayout(new GridBagLayout());
		final JLabel title = new JLabel("INSERT CREDENTIALS");
		title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30)); //TODO resize based on frame dimension
		title.setOpaque(true);
		this.setColors(title);
		final JLabel userLabel = new JLabel("Username:");
		userLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15)); //TODO resize based on frame dimension
		this.setColors(userLabel);
		final JLabel passwordLabel = new JLabel("Password:");
		passwordLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15)); //TODO resize based on frame dimension
		this.setColors(passwordLabel);
		final JTextField userField = new JTextField("Insert here your username");
		final JPasswordField passwordField = new JPasswordField("Insert here your password"); //TODO set the restrictions
		
		final GridBagConstraints constraintsC = new GridBagConstraints();
//		constraintsC.anchor = GridBagConstraints.CENTER;
//		constraintsC.fill = GridBagConstraints.BOTH;
//		constraintsC.insets = new Insets(0, 0, 0, 5);
		constraintsC.gridx = 0;
		constraintsC.gridy = 0;
		constraintsC.gridwidth = 2;
//        constraintsC.weightx = 0.5;
//        constraintsC.weighty = 0.5;
		pCenter.add(title, constraintsC);
		constraintsC.anchor = GridBagConstraints.WEST;
		constraintsC.gridy++;
		pCenter.add(userLabel,constraintsC);
		constraintsC.anchor = GridBagConstraints.CENTER;
//		constraintsC.anchor = GridBagConstraints.RELATIVE;
		constraintsC.gridx++;
		pCenter.add(userField,constraintsC);
		constraintsC.anchor = GridBagConstraints.WEST;
		constraintsC.gridy++;
		constraintsC.gridx = 0;
		pCenter.add(passwordLabel, constraintsC);
		constraintsC.anchor = GridBagConstraints.CENTER;
        constraintsC.gridx++;
        pCenter.add(passwordField,constraintsC);
//		pCenter.add(userFiled,constraintsC );
//		constraintsC.gridy++;
//		constraintsC.gridx = 0;
//		pCenter.add(passwordLabel, constraintsC);
//		constraintsC.gridx++;
//		constraintsC.anchor = GridBagConstraints.CENTER;

//		pCenter.add(passwordField, constraintsC);
		
		final JPanel pSouth = new JPanel();
		pSouth.setOpaque(false);
		final JButton backButton = new JButton("back");
		backButton.addActionListener(e -> this.backMainMenu());
		final JButton logButton = new JButton("Log");
		logButton.addActionListener(e -> this.controllerLogin.tryLog(userField.getText(),passwordField.getPassword()));
		final GridBagConstraints constraintsS = new GridBagConstraints();
		constraintsS.anchor = GridBagConstraints.CENTER;
		constraintsS.fill = GridBagConstraints.BOTH;
		constraintsS.gridx = 0;
		constraintsS.gridy = 0;
		pSouth.add(backButton,constraintsS);
		constraintsS.gridx++;
		pSouth.add(logButton, constraintsS);
		
		this.add(pCenter, BorderLayout.CENTER);
		this.add(pSouth, BorderLayout.SOUTH);
	}

	@Override
	public void backMainMenu() {
		int choice = JOptionPane.showConfirmDialog(null, "Come back to main menu?\n"+"Your credential won't be save.", "Main Menu", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if(choice == 0) {
			this.controllerLogin.backToMainMenu();
		}
	}
	
	private void setColors(JComponent component) {
		component.setBackground(BACKGROUND_COLOR);
		component.setForeground(LETTERS_COLOR);
	}
}
