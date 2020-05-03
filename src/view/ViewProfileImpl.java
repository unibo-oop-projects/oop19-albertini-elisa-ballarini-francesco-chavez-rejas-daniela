package view;

import javax.swing.JPanel;

import controller.ControllerProfile;
import controller.ProfileImpl;
import login.Player;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JTextField;
import java.awt.Component;
import javax.swing.Box;
import javax.swing.ImageIcon;

public class ViewProfileImpl extends JPanel implements View {

	private static final long serialVersionUID = 1L;

	private final ControllerProfile controller;
	private final Player currentPlayer;
	private Dimension frameDim;
	private JTextField txtName;
	private JTextField txtEt;
	private JTextField txtPaese;
	private JTextField txtPunteggio;

	public ViewProfileImpl(final ProfileImpl profileImpl) {
		this.controller = profileImpl;
		this.currentPlayer = this.controller.getPlayer();

	}

	@Override
	public void initView(Dimension frameDimension) {
		this.frameDim = frameDimension;
		setLayout(new BorderLayout(0, 0));

		final JPanel pCenter = new JPanel();
		pCenter.setBackground(Color.BLACK);
		add(pCenter, BorderLayout.CENTER);
		final GridBagLayout gbl_panel_1 = new GridBagLayout();
		gbl_panel_1.columnWidths = new int[] { 0, 0, 0 };
		gbl_panel_1.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_panel_1.columnWeights = new double[] { 1.0, 1.0, Double.MIN_VALUE };
		gbl_panel_1.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.0, 1.0, 1.0, Double.MIN_VALUE };
		pCenter.setLayout(gbl_panel_1);

		final Component verticalGlue_4 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_4 = new GridBagConstraints();
		gbc_verticalGlue_4.gridwidth = 2;
		gbc_verticalGlue_4.insets = new Insets(0, 0, 5, 5);
		gbc_verticalGlue_4.gridx = 0;
		gbc_verticalGlue_4.gridy = 0;
		pCenter.add(verticalGlue_4, gbc_verticalGlue_4);

		final JLabel titleLabel = new JLabel("PLAYER PROFILE:");
		titleLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30));
		titleLabel.setForeground(Color.GREEN);
		final GridBagConstraints gbc_lblPlayerProfile = new GridBagConstraints();
		gbc_lblPlayerProfile.anchor = GridBagConstraints.SOUTH;
		gbc_lblPlayerProfile.gridwidth = 2;
		gbc_lblPlayerProfile.insets = new Insets(0, 0, 5, 0);
		gbc_lblPlayerProfile.gridx = 0;
		gbc_lblPlayerProfile.gridy = 1;
		pCenter.add(titleLabel, gbc_lblPlayerProfile);

		final JLabel userLabel = new JLabel("Username:");
		this.colorsAndFontMinorLabel(userLabel);
		final GridBagConstraints gbc_lblUsername = new GridBagConstraints();
		gbc_lblUsername.fill = GridBagConstraints.VERTICAL;
		gbc_lblUsername.anchor = GridBagConstraints.EAST;
		gbc_lblUsername.insets = new Insets(0, 0, 5, 5);
		gbc_lblUsername.gridx = 0;
		gbc_lblUsername.gridy = 2;
		pCenter.add(userLabel, gbc_lblUsername);

		this.txtName = new JTextField();
		this.txtName.setText(this.currentPlayer.getName());
		final GridBagConstraints gbc_txtName = new GridBagConstraints();
		gbc_txtName.anchor = GridBagConstraints.WEST;
		gbc_txtName.insets = new Insets(0, 0, 5, 0);
		gbc_txtName.gridx = 1;
		gbc_txtName.gridy = 2;
		pCenter.add(txtName, gbc_txtName);
		this.txtName.setColumns(10);

		final JLabel ageLabel = new JLabel("Age: ");
		this.colorsAndFontMinorLabel(ageLabel);
		final GridBagConstraints gbc_lblAge = new GridBagConstraints();
		gbc_lblAge.fill = GridBagConstraints.VERTICAL;
		gbc_lblAge.anchor = GridBagConstraints.EAST;
		gbc_lblAge.insets = new Insets(0, 0, 5, 5);
		gbc_lblAge.gridx = 0;
		gbc_lblAge.gridy = 3;
		pCenter.add(ageLabel, gbc_lblAge);

		this.txtEt = new JTextField();
		this.txtEt.setText(String.valueOf(this.currentPlayer.getAge()));
		GridBagConstraints gbc_txtEt = new GridBagConstraints();
		gbc_txtEt.anchor = GridBagConstraints.WEST;
		gbc_txtEt.insets = new Insets(0, 0, 5, 0);
		gbc_txtEt.gridx = 1;
		gbc_txtEt.gridy = 3;
		pCenter.add(txtEt, gbc_txtEt);
		this.txtEt.setColumns(10);

		final JLabel countryLabel = new JLabel("Country: ");
		this.colorsAndFontMinorLabel(countryLabel);
		final GridBagConstraints gbc_lblCountry = new GridBagConstraints();
		gbc_lblCountry.anchor = GridBagConstraints.EAST;
		gbc_lblCountry.insets = new Insets(0, 0, 5, 5);
		gbc_lblCountry.gridx = 0;
		gbc_lblCountry.gridy = 4;
		pCenter.add(countryLabel, gbc_lblCountry);

		this.txtPaese = new JTextField();
		this.txtPaese.setText(this.currentPlayer.getCountry());
		GridBagConstraints gbc_txtPaese = new GridBagConstraints();
		gbc_txtPaese.anchor = GridBagConstraints.WEST;
		gbc_txtPaese.insets = new Insets(0, 0, 5, 0);
		gbc_txtPaese.gridx = 1;
		gbc_txtPaese.gridy = 4;
		pCenter.add(txtPaese, gbc_txtPaese);
		this.txtPaese.setColumns(10);

		final JLabel scoreLabel = new JLabel("Best score:");
		this.colorsAndFontMinorLabel(scoreLabel);
		final GridBagConstraints gbc_lblBestScore = new GridBagConstraints();
		gbc_lblBestScore.anchor = GridBagConstraints.EAST;
		gbc_lblBestScore.insets = new Insets(0, 0, 5, 5);
		gbc_lblBestScore.gridx = 0;
		gbc_lblBestScore.gridy = 5;
		pCenter.add(scoreLabel, gbc_lblBestScore);

		this.txtPunteggio = new JTextField();
		this.txtPunteggio.setText(String.valueOf(this.currentPlayer.getBestScore()));
		final GridBagConstraints gbc_txtPunteggio = new GridBagConstraints();
		gbc_txtPunteggio.anchor = GridBagConstraints.WEST;
		gbc_txtPunteggio.insets = new Insets(0, 0, 5, 0);
		gbc_txtPunteggio.gridx = 1;
		gbc_txtPunteggio.gridy = 5;
		pCenter.add(txtPunteggio, gbc_txtPunteggio);
		this.txtPunteggio.setColumns(10);

		final JButton modifyButton = new JButton("modify");
		this.colorsAndFontButton(modifyButton);
		modifyButton.addActionListener(e -> this.changeState((JButton) e.getSource()));
		final GridBagConstraints gbc_btnModify = new GridBagConstraints();
		gbc_btnModify.anchor = GridBagConstraints.EAST;
		gbc_btnModify.insets = new Insets(0, 0, 5, 5);
		gbc_btnModify.gridx = 0;
		gbc_btnModify.gridy = 6;
		pCenter.add(modifyButton, gbc_btnModify);

		final JButton logoutButton = new JButton("logout");
		this.colorsAndFontButton(logoutButton);
		logoutButton.addActionListener(e -> this.controller.logout());
		final GridBagConstraints gbc_btnLogout = new GridBagConstraints();
		gbc_btnLogout.anchor = GridBagConstraints.WEST;
		gbc_btnLogout.insets = new Insets(0, 0, 5, 0);
		gbc_btnLogout.gridx = 1;
		gbc_btnLogout.gridy = 6;
		pCenter.add(logoutButton, gbc_btnLogout);

		final JButton menuButton = new JButton("Menu");
		this.colorsAndFontButton(menuButton);
		menuButton.addActionListener(e -> this.controller.backToMenu());
		final GridBagConstraints gbc_btnMenu = new GridBagConstraints();
		gbc_btnMenu.insets = new Insets(0, 0, 5, 0);
		gbc_btnMenu.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnMenu.gridwidth = 2;
		gbc_btnMenu.gridx = 0;
		gbc_btnMenu.gridy = 7;
		pCenter.add(menuButton, gbc_btnMenu);

		Component verticalGlue_3 = Box.createVerticalGlue();
		GridBagConstraints gbc_verticalGlue_3 = new GridBagConstraints();
		gbc_verticalGlue_3.gridwidth = 2;
		gbc_verticalGlue_3.insets = new Insets(0, 0, 0, 5);
		gbc_verticalGlue_3.gridx = 0;
		gbc_verticalGlue_3.gridy = 8;
		pCenter.add(verticalGlue_3, gbc_verticalGlue_3);

		Component verticalStrut = Box.createVerticalStrut(this.frameDim.height / 5);
		add(verticalStrut, BorderLayout.SOUTH);

		Component horizontalStrut_1 = Box.createHorizontalStrut(this.frameDim.width / 15);
		add(horizontalStrut_1, BorderLayout.WEST);

		Component horizontalStrut_2 = Box.createHorizontalStrut(this.frameDim.width / 15);
		add(horizontalStrut_2, BorderLayout.EAST);

		Component verticalStrut_1 = Box.createVerticalStrut(this.frameDim.height / 5);
		add(verticalStrut_1, BorderLayout.NORTH);

		this.notEditableAllFields();
	}

	private void changeState(final JButton stateButton) {
		if (stateButton.getText().equals("modify") && !this.txtEt.isEnabled()) {
			this.modifyState();
			stateButton.setText("save");
		} else {
			try {
				this.controller.saveChanges(this.txtPaese.getText(), Integer.parseInt(this.txtEt.getText()));
				stateButton.setText("modify");
				this.notEditableAllFields();
			} catch (NumberFormatException exception) {
				JOptionPane.showMessageDialog(this, "Age has to be a number.", "Age", JOptionPane.ERROR_MESSAGE);
			} catch (IllegalArgumentException wrongFileds) {
				JOptionPane.showMessageDialog(this, "All fileds have to be fill\n and age > 0 \n to save changes.",
						"Empty field/s", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	private void notEditableAllFields() {
		this.txtName.setEnabled(false);
		this.txtEt.setEnabled(false);
		this.txtPaese.setEnabled(false);
		this.txtPunteggio.setEnabled(false);
	}

	private void modifyState() {
		this.txtEt.setEnabled(true);
		this.txtPaese.setEnabled(true);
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
