package view;

import javax.swing.JPanel;

import controller.ControllerProfile;
import controller.ProfileImpl;
import login.Player;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JTextField;

public class ViewProfileImpl extends JPanel implements View {
	
	private static final long serialVersionUID = 1L;
	
	private final ControllerProfile controller;
	private final Player currentPlayer;
	private Dimension frameDim;
	private JTextField txtName;
	private JTextField txtEt;
	private JTextField txtPaese;
	private JTextField txtPunteggio;

	//TODO Refactor all fonts and dimensions
	public ViewProfileImpl(final ProfileImpl profileImpl) {
		this.controller = profileImpl;
		this.currentPlayer = this.controller.getPlayer();
	}
	
	private void initView() {
setLayout(new BorderLayout(0, 0));
		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		GridBagLayout gbl_panel_1 = new GridBagLayout();
		gbl_panel_1.columnWidths = new int[]{0, 0, 0};
		gbl_panel_1.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
		gbl_panel_1.columnWeights = new double[]{1.0, 1.0, Double.MIN_VALUE};
		gbl_panel_1.rowWeights = new double[]{1.0, 1.0, 1.0, 1.0, 1.0, 0.0, 1.0, Double.MIN_VALUE};
		panel_1.setLayout(gbl_panel_1);
		
		JLabel lblPlayerProfile = new JLabel("PLAYER PROFILE:");
		GridBagConstraints gbc_lblPlayerProfile = new GridBagConstraints();
		gbc_lblPlayerProfile.anchor = GridBagConstraints.SOUTH;
		gbc_lblPlayerProfile.gridwidth = 2;
		gbc_lblPlayerProfile.insets = new Insets(0, 0, 5, 0);
		gbc_lblPlayerProfile.gridx = 0;
		gbc_lblPlayerProfile.gridy = 0;
		panel_1.add(lblPlayerProfile, gbc_lblPlayerProfile);
		
		JLabel lblUsername = new JLabel("Username:");
		GridBagConstraints gbc_lblUsername = new GridBagConstraints();
		gbc_lblUsername.fill = GridBagConstraints.VERTICAL;
		gbc_lblUsername.anchor = GridBagConstraints.EAST;
		gbc_lblUsername.insets = new Insets(0, 0, 5, 5);
		gbc_lblUsername.gridx = 0;
		gbc_lblUsername.gridy = 1;
		panel_1.add(lblUsername, gbc_lblUsername);
		
		txtName = new JTextField();
		txtName.setText(this.currentPlayer.getName());
		GridBagConstraints gbc_txtName = new GridBagConstraints();
		gbc_txtName.anchor = GridBagConstraints.WEST;
		gbc_txtName.insets = new Insets(0, 0, 5, 0);
		gbc_txtName.gridx = 1;
		gbc_txtName.gridy = 1;
		panel_1.add(txtName, gbc_txtName);
		txtName.setColumns(10);
		
		JLabel lblAge = new JLabel("Age: ");
		GridBagConstraints gbc_lblAge = new GridBagConstraints();
		gbc_lblAge.fill = GridBagConstraints.VERTICAL;
		gbc_lblAge.anchor = GridBagConstraints.EAST;
		gbc_lblAge.insets = new Insets(0, 0, 5, 5);
		gbc_lblAge.gridx = 0;
		gbc_lblAge.gridy = 2;
		panel_1.add(lblAge, gbc_lblAge);
		
		txtEt = new JTextField();
		txtEt.setText(String.valueOf(this.currentPlayer.getAge()));
		GridBagConstraints gbc_txtEt = new GridBagConstraints();
		gbc_txtEt.anchor = GridBagConstraints.WEST;
		gbc_txtEt.insets = new Insets(0, 0, 5, 0);
		gbc_txtEt.gridx = 1;
		gbc_txtEt.gridy = 2;
		panel_1.add(txtEt, gbc_txtEt);
		txtEt.setColumns(10);
		
		JLabel lblCountry = new JLabel("Country: ");
		GridBagConstraints gbc_lblCountry = new GridBagConstraints();
		gbc_lblCountry.anchor = GridBagConstraints.EAST;
		gbc_lblCountry.insets = new Insets(0, 0, 5, 5);
		gbc_lblCountry.gridx = 0;
		gbc_lblCountry.gridy = 3;
		panel_1.add(lblCountry, gbc_lblCountry);
		
		txtPaese = new JTextField();
		txtPaese.setText(this.currentPlayer.getCountry());
		GridBagConstraints gbc_txtPaese = new GridBagConstraints();
		gbc_txtPaese.anchor = GridBagConstraints.WEST;
		gbc_txtPaese.insets = new Insets(0, 0, 5, 0);
		gbc_txtPaese.gridx = 1;
		gbc_txtPaese.gridy = 3;
		panel_1.add(txtPaese, gbc_txtPaese);
		txtPaese.setColumns(10);
		
		JLabel lblBestScore = new JLabel("Best score:");
		GridBagConstraints gbc_lblBestScore = new GridBagConstraints();
		gbc_lblBestScore.anchor = GridBagConstraints.EAST;
		gbc_lblBestScore.insets = new Insets(0, 0, 5, 5);
		gbc_lblBestScore.gridx = 0;
		gbc_lblBestScore.gridy = 4;
		panel_1.add(lblBestScore, gbc_lblBestScore);
		
		txtPunteggio = new JTextField();
		txtPunteggio.setText(String.valueOf(this.currentPlayer.getBestScore()));
		GridBagConstraints gbc_txtPunteggio = new GridBagConstraints();
		gbc_txtPunteggio.anchor = GridBagConstraints.WEST;
		gbc_txtPunteggio.insets = new Insets(0, 0, 5, 0);
		gbc_txtPunteggio.gridx = 1;
		gbc_txtPunteggio.gridy = 4;
		panel_1.add(txtPunteggio, gbc_txtPunteggio);
		txtPunteggio.setColumns(10);
		
		//FIXME change the way the button works
		JButton btnModify = new JButton("modify");
		btnModify.addActionListener(e -> this.changeState((JButton)e.getSource()));
		GridBagConstraints gbc_btnModify = new GridBagConstraints();
		gbc_btnModify.anchor = GridBagConstraints.EAST;
		gbc_btnModify.insets = new Insets(0, 0, 5, 5);
		gbc_btnModify.gridx = 0;
		gbc_btnModify.gridy = 5;
		panel_1.add(btnModify, gbc_btnModify);
		
		JButton btnLogout = new JButton("log-out");
		btnLogout.addActionListener(e -> this.controller.logout());
		GridBagConstraints gbc_btnLogout = new GridBagConstraints();
		gbc_btnLogout.anchor = GridBagConstraints.WEST;
		gbc_btnLogout.insets = new Insets(0, 0, 5, 0);
		gbc_btnLogout.gridx = 1;
		gbc_btnLogout.gridy = 5;
		panel_1.add(btnLogout, gbc_btnLogout);
		
		JButton btnMenu = new JButton("Menu");
		btnMenu.addActionListener(e -> this.controller.backToMenu());
		GridBagConstraints gbc_btnMenu = new GridBagConstraints();
		gbc_btnMenu.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnMenu.gridwidth = 2;
		gbc_btnMenu.gridx = 0;
		gbc_btnMenu.gridy = 6;
		panel_1.add(btnMenu, gbc_btnMenu);
		
		this.notEditableAllFields();
	}

	private void changeState(final JButton stateButton) {
		if(stateButton.getText().equals("modify") && !this.txtEt.isEditable()) {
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
				JOptionPane.showMessageDialog(this, "All fileds have to be fill\n and age > 0 \n to save changes.", "Empty field/s",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}

//	private void save() {
////		if (this.check()) {
//			try {
//				this.controller.saveChanges(this.txtPaese.getText(), Integer.parseInt(this.txtEt.getText()));
////				this.updateInfo();
//				this.notEditableAllFields();
//			} catch (NumberFormatException exception) {
//				JOptionPane.showMessageDialog(this, "Age has to be a number.", "Age", JOptionPane.ERROR_MESSAGE);
//			} 
//		}
//	}

//	private void updateInfo() {
//		this.txtPaese.setText(this.currentPlayer.getCountry());
//		this.txtEt.setText(String.valueOf(this.currentPlayer.getAge()));
//	}

	private void notEditableAllFields() {
		this.txtName.setEditable(false);
		this.txtEt.setEditable(false);
		this.txtPaese.setEditable(false);
		this.txtPunteggio.setEditable(false);
	}
	
	private void modifyState() {
		this.txtEt.setEditable(true);
		this.txtPaese.setEditable(true);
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
