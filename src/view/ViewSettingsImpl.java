package view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import controller.ControllerSettings;
import factories.EnumFactory;
import level.Levels;
import utility.UtilsCustom;
import java.awt.Insets;

public class ViewSettingsImpl extends JPanel implements ViewSettings {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static int MAX_LEVEL = 5;
	private final static int MIN_LEVEL = 1;
	private final ControllerSettings controllerSettings;
	private Dimension frameDim;

	public ViewSettingsImpl(ControllerSettings controller) {
		this.controllerSettings = controller;

	}

	@Override
	public void initView(Dimension frameDimension) {
		this.frameDim = frameDimension;
		
		setLayout(new BorderLayout(0, 0));
		
		final JPanel pCenter = new JPanel();
		pCenter.setBackground(Color.CYAN);
		add(pCenter, BorderLayout.CENTER);
		GridBagLayout gbl_pCenter = new GridBagLayout();
		gbl_pCenter.columnWidths = new int[]{0, 0, 0};
		gbl_pCenter.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0};
		gbl_pCenter.columnWeights = new double[]{1.0, 1.0, Double.MIN_VALUE};
		gbl_pCenter.rowWeights = new double[]{1.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 1.0, Double.MIN_VALUE};
		pCenter.setLayout(gbl_pCenter);
		
		final Component verticalGlue_3 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_3 = new GridBagConstraints();
		gbc_verticalGlue_3.gridwidth = 2;
		gbc_verticalGlue_3.insets = new Insets(0, 0, 5, 0);
		gbc_verticalGlue_3.gridx = 0;
		gbc_verticalGlue_3.gridy = 0;
		pCenter.add(verticalGlue_3, gbc_verticalGlue_3);
		
		final JLabel lblSettings = new JLabel("SETTINGS");
		lblSettings.setFont(new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 10));
		lblSettings.setForeground(Color.WHITE);
		final GridBagConstraints gbc_lblSettings = new GridBagConstraints();
		gbc_lblSettings.gridwidth = 2;
		gbc_lblSettings.insets = new Insets(0, 0, 5, 0);
		gbc_lblSettings.gridx = 0;
		gbc_lblSettings.gridy = 1;
		pCenter.add(lblSettings, gbc_lblSettings);
		
		final Component verticalGlue = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue = new GridBagConstraints();
		gbc_verticalGlue.gridwidth = 2;
		gbc_verticalGlue.insets = new Insets(0, 0, 5, 0);
		gbc_verticalGlue.gridx = 0;
		gbc_verticalGlue.gridy = 2;
		pCenter.add(verticalGlue, gbc_verticalGlue);
		
		final JLabel lblUseCustomPiece = new JLabel("use custom piece?");
		this.colorsAndFontMinorLabel(lblUseCustomPiece);
		final GridBagConstraints gbc_lblUseCustomPiece = new GridBagConstraints();
		gbc_lblUseCustomPiece.anchor = GridBagConstraints.EAST;
		gbc_lblUseCustomPiece.insets = new Insets(0, 0, 5, 5);
		gbc_lblUseCustomPiece.gridx = 0;
		gbc_lblUseCustomPiece.gridy = 3;
		pCenter.add(lblUseCustomPiece, gbc_lblUseCustomPiece);
		
		final Checkbox checkCustomBox = new Checkbox();
		checkCustomBox.addItemListener(new ItemListener() {

			@Override
			public void itemStateChanged(ItemEvent e) {
				// TODO I have to change the state through a controll or logic impl
				UtilsCustom.setCheckUse(checkCustomBox.getState());
			}
		});
		GridBagConstraints gbc_chckbxCustom = new GridBagConstraints();
		gbc_chckbxCustom.anchor = GridBagConstraints.WEST;
		gbc_chckbxCustom.insets = new Insets(0, 0, 5, 0);
		gbc_chckbxCustom.gridx = 1;
		gbc_chckbxCustom.gridy = 3;
		pCenter.add(checkCustomBox, gbc_chckbxCustom);
		
		final JLabel lblStartSpeed = new JLabel("start speed");
		this.colorsAndFontMinorLabel(lblStartSpeed);
		GridBagConstraints gbc_lblStartSpeed = new GridBagConstraints();
		gbc_lblStartSpeed.insets = new Insets(0, 0, 5, 5);
		gbc_lblStartSpeed.anchor = GridBagConstraints.EAST;
		gbc_lblStartSpeed.gridx = 0;
		gbc_lblStartSpeed.gridy = 4;
		pCenter.add(lblStartSpeed, gbc_lblStartSpeed);
		
		final JComboBox<String> listStartSpeed = new JComboBox<>();
		int j = 1;
		for (int i = MIN_LEVEL; i <= MAX_LEVEL; i++) {
			listStartSpeed.addItem("Level " + j);
			j++;
		}
		listStartSpeed.addActionListener( e -> {
				int chosenLevel = listStartSpeed.getSelectedIndex() + 1;
				switch (chosenLevel) {
				case 1:
					controllerSettings.setStartLevel(Levels.LEVEL_1);
					break;
				case 2:
					controllerSettings.setStartLevel(Levels.LEVEL_2);
					break;
				case 3:
					controllerSettings.setStartLevel(Levels.LEVEL_3);
					break;
				case 4:
					controllerSettings.setStartLevel(Levels.LEVEL_4);
					break;
				case 5:
					controllerSettings.setStartLevel(Levels.LEVEL_5);
					break;
				}
		});
		final GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.anchor = GridBagConstraints.WEST;
		gbc_comboBox.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox.gridx = 1;
		gbc_comboBox.gridy = 4;
		pCenter.add(listStartSpeed, gbc_comboBox);
		
		final Component verticalGlue_1 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_1 = new GridBagConstraints();
		gbc_verticalGlue_1.gridwidth = 2;
		gbc_verticalGlue_1.insets = new Insets(0, 0, 5, 0);
		gbc_verticalGlue_1.gridx = 0;
		gbc_verticalGlue_1.gridy = 5;
		pCenter.add(verticalGlue_1, gbc_verticalGlue_1);
		
		final JButton btnBack = new JButton("BACK");
		this.colorsAndFontButton(btnBack);
		btnBack.addActionListener(e -> this.controllerSettings.backToMenu());
		final GridBagConstraints gbc_btnBack = new GridBagConstraints();
		gbc_btnBack.anchor = GridBagConstraints.EAST;
		gbc_btnBack.insets = new Insets(0, 0, 5, 5);
		gbc_btnBack.gridx = 0;
		gbc_btnBack.gridy = 6;
		pCenter.add(btnBack, gbc_btnBack);
		
		final JButton btnStart = new JButton("START");
		this.colorsAndFontButton(btnStart);
		btnStart.addActionListener(e -> {
			if (checkCustomBox.getState()) {
			controllerSettings.setCustomList();
		}
		this.controllerSettings.chageController(EnumFactory.GAME);
	});
		final GridBagConstraints gbc_btnStart = new GridBagConstraints();
		gbc_btnStart.insets = new Insets(0, 0, 5, 0);
		gbc_btnStart.anchor = GridBagConstraints.WEST;
		gbc_btnStart.gridx = 1;
		gbc_btnStart.gridy = 6;
		pCenter.add(btnStart, gbc_btnStart);
		
		final Component verticalGlue_2 = Box.createVerticalGlue();
		final GridBagConstraints gbc_verticalGlue_2 = new GridBagConstraints();
		gbc_verticalGlue_2.gridwidth = 2;
		gbc_verticalGlue_2.gridx = 0;
		gbc_verticalGlue_2.gridy = 7;
		pCenter.add(verticalGlue_2, gbc_verticalGlue_2);
		
		final Component structEast = Box.createHorizontalStrut(this.frameDim.width / 7);
		add(structEast, BorderLayout.EAST);

		final Component structWest = Box.createHorizontalStrut(this.frameDim.width / 7);
		add(structWest, BorderLayout.WEST);

		final Component structNorth = Box.createVerticalStrut(this.frameDim.height/ 5);
		add(structNorth, BorderLayout.NORTH);

		final Component structSouth = Box.createVerticalStrut(this.frameDim.height / 5);
		add(structSouth, BorderLayout.SOUTH);
		
//		this.setLayout(new BorderLayout());
//
//		Component rigidArea = Box.createRigidArea(new Dimension(30, 30));
//		add(rigidArea, BorderLayout.NORTH);
//
//		Component rigidArea_1 = Box.createRigidArea(new Dimension(30, 30));
//		add(rigidArea_1, BorderLayout.SOUTH);
//
//		Component rigidArea_2 = Box.createRigidArea(new Dimension(30, 30));
//		add(rigidArea_2, BorderLayout.WEST);
//
//		Component rigidArea_3 = Box.createRigidArea(new Dimension(30, 30));
//		add(rigidArea_3, BorderLayout.EAST);
//
//		final JPanel cPanel = new JPanel();
//		cPanel.setLayout(new GridBagLayout());
//		cPanel.setBorder(new TitledBorder("SETTINGS"));
//		Checkbox checkCustomBox = new Checkbox("Use Custom Pieces");
//		checkCustomBox.addItemListener(new ItemListener() {
//
//			@Override
//			public void itemStateChanged(ItemEvent e) {
//				// TODO I have to change the state through a controll or logic impl
//				UtilsCustom.setCheckUse(checkCustomBox.getState());
//			}
//		});
//
//		// FIXME is this necessary?
//		if (this.controllerSettings.isPlayerPresent()) {
//			checkCustomBox.setLabel("Use your Custom Pieces");
//		}
//
//		JLabel speedLabel = new JLabel("Select the initial speed of the game:");
//
//		JComboBox<String> listStartSpeed = new JComboBox<>();
//		int j = 1;
//		for (int i = MIN_LEVEL; i <= MAX_LEVEL; i++) {
//			listStartSpeed.addItem("Level " + j);
//			j++;
//		}
//		listStartSpeed.addActionListener(new ActionListener() {
//
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				// TODO I have to pass through a controller/logic implementation to set the
//				// speed
//				int chosenLevel = listStartSpeed.getSelectedIndex() + 1;
//				switch (chosenLevel) {
//				case 1:
//					controllerSettings.setStartLevel(Levels.LEVEL_1);
//					break;
//				case 2:
//					controllerSettings.setStartLevel(Levels.LEVEL_2);
//					break;
//				case 3:
//					controllerSettings.setStartLevel(Levels.LEVEL_3);
//					break;
//				case 4:
//					controllerSettings.setStartLevel(Levels.LEVEL_4);
//					break;
//				case 5:
//					controllerSettings.setStartLevel(Levels.LEVEL_5);
//					break;
//				}
//			}
//		});
//
//		final GridBagConstraints c = new GridBagConstraints();
//		c.fill = GridBagConstraints.HORIZONTAL;
//		c.anchor = GridBagConstraints.CENTER;
//		c.gridx = 0;
//		c.gridy = 0;
//		cPanel.add(checkCustomBox, c);
//		c.gridy++;
//		cPanel.add(speedLabel, c);
//		c.gridy++;
//		cPanel.add(listStartSpeed, c);
//
//		JPanel sPanel = new JPanel();
//		sPanel.setLayout(new GridBagLayout());
//		final JButton mainMenuButton = new JButton("Back to Main Menu");
//		mainMenuButton.addActionListener(e -> this.controllerSettings.backToMenu());
//		final JButton gameButton = new JButton("Start game!");
//		gameButton.addActionListener(e -> {
//			if (checkCustomBox.getState()) {
//				controllerSettings.setCustomList();
//			}
//			this.controllerSettings.chageController(EnumFactory.GAME);
//		});
//		final GridBagConstraints cSouth = new GridBagConstraints();
//		cSouth.fill = GridBagConstraints.HORIZONTAL;
//		cSouth.anchor = GridBagConstraints.EAST;
//		cSouth.gridx = 0;
//		cSouth.gridy = 0;
//		sPanel.add(mainMenuButton, cSouth);
//		cSouth.anchor = GridBagConstraints.WEST;
//		cSouth.gridx++;
//		sPanel.add(gameButton, cSouth);
//
//		this.add(cPanel, BorderLayout.CENTER);
//		this.add(sPanel, BorderLayout.SOUTH);
	}

	@Override
	public JPanel getMainPanel() {
		return this;
	}
	
	private void colorsAndFontButton(final JComponent component) {
		final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30);
		component.setBackground(Color.WHITE);
		component.setForeground(Color.CYAN);
		component.setFont(tempFont);
	}

	private void colorsAndFontMinorLabel(final JLabel component) {
		final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 20);
		component.setBackground(Color.CYAN);
		component.setForeground(Color.WHITE);
		component.setFont(tempFont);
	}

	@Override
	public void paintComponent(final Graphics g) {

		final Image background = (new ImageIcon(ClassLoader.getSystemResource("backgroundStartGUI1.jpg"))).getImage();
		g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);

	}

}
