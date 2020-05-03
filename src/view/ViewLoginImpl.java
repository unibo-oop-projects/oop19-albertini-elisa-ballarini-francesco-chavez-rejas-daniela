package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.ControllerLogin;
import login.LoginTypes;

public class ViewLoginImpl extends JPanel implements View {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Color BACKGROUND_COLOR = Color.BLUE;
	private static final Color LETTERS_COLOR= Color.WHITE;
	
	private final ControllerLogin controllerLogin;
	
	private Dimension frameDim;

	
	public ViewLoginImpl(ControllerLogin controllerLogin) {
		this.controllerLogin = controllerLogin;
	}
	

	private void initView() {
		this.setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		final JPanel pCenter = new JPanel();
		pCenter.setOpaque(false);
		pCenter.setLayout(new GridBagLayout());
		final JLabel title = new JLabel("CHOOSE LOGIN");
		title.setHorizontalAlignment(JLabel.HORIZONTAL);
		title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30)); //TODO resize based on frame dimension
		title.setOpaque(true);
		this.setColors(title);
		final JButton userButton = new JButton("Existing user");
		userButton.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.OLD));
		final JButton newUserButton = new JButton("Create new user");
		final GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 0;
		c.gridy = 0;
		c.gridwidth = 2;
//		c.anchor = GridBagConstraints.CENTER;
		pCenter.add(title,c);
		c.gridwidth = 1;
		c.gridy++;
		c.anchor = GridBagConstraints.WEST;
		pCenter.add(userButton,c);
		c.gridx++;
		c.anchor = GridBagConstraints.EAST;
		pCenter.add(newUserButton,c );
		final JPanel pSouth = new JPanel();
		newUserButton.addActionListener(e -> this.controllerLogin.switchView(LoginTypes.NEW));
		final JButton back = new JButton("Back");
		back.addActionListener(e -> this.controllerLogin.backToMenu());
		pSouth.add(back);
		this.add(pCenter, BorderLayout.CENTER);
		this.add(pSouth, BorderLayout.SOUTH);
	}
	
	private void setColors(final JComponent component) {
		component.setBackground(BACKGROUND_COLOR);
		component.setForeground(LETTERS_COLOR);
	}

	@Override
	public JPanel getMainPanel() {
		return this;
	}

	@Override
	public void setDimension(final Dimension frameDimension) {
		this.frameDim = frameDimension;
		this.initView();
	}

}
