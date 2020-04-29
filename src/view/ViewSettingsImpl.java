package view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import controller.ControllerSettings;
import factories.EnumFactory;
import level.Levels;
import utility.UtilsCustom;

public class ViewSettingsImpl extends JPanel implements ViewSettings {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static int MAX_LEVEL = 5;
	private final static int MIN_LEVEL = 1;
	private ControllerSettings controllerSettings;
	
	public ViewSettingsImpl(ControllerSettings controller) {
		this.controllerSettings = controller;
		this.setLayout(new BorderLayout());
		
		Component rigidArea = Box.createRigidArea(new Dimension(30, 30));
		add(rigidArea, BorderLayout.NORTH);

		Component rigidArea_1 = Box.createRigidArea(new Dimension(30, 30));
		add(rigidArea_1, BorderLayout.SOUTH);

		Component rigidArea_2 = Box.createRigidArea(new Dimension(30, 30));
		add(rigidArea_2, BorderLayout.WEST);

		Component rigidArea_3 = Box.createRigidArea(new Dimension(30, 30));
		add(rigidArea_3, BorderLayout.EAST);
		
		final JPanel cPanel = new JPanel();
		cPanel.setLayout(new GridBagLayout());
		cPanel.setBorder(new TitledBorder("SETTINGS"));
		Checkbox checkCustomBox = new Checkbox("Use Custom Pieces");
		checkCustomBox.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent e) {
				//TODO I have to change the state through a controll or logic impl
				UtilsCustom.setCheckUse(checkCustomBox.getState());
			}
		});
		
		//FIXME is this necessary?
		if(this.controllerSettings.isPlayerPresent()) {
			checkCustomBox.setLabel("Use your Custom Pieces");
		}

		JLabel speedLabel = new JLabel("Select the initial speed of the game:");

		JComboBox<String> listStartSpeed = new JComboBox<>();
		int j = 1;
		for (int i = MIN_LEVEL ; i <= MAX_LEVEL; i++) {
			listStartSpeed.addItem("Level "+j);
			j++;
		}
		listStartSpeed.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				//TODO I have to pass through a controller/logic implementation to set the speed
				int chosenLevel = listStartSpeed.getSelectedIndex()+1;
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
			}
		});

		final GridBagConstraints c = new GridBagConstraints();
		c.fill = GridBagConstraints.HORIZONTAL;
		c.anchor = GridBagConstraints.CENTER;
		c.gridx = 0;
		c.gridy = 0;
		cPanel.add(checkCustomBox, c);
		c.gridy++;
		cPanel.add(speedLabel, c);
		c.gridy++;
		cPanel.add(listStartSpeed, c);
		
		JPanel sPanel = new JPanel();
		sPanel.setLayout(new GridBagLayout());
		final JButton mainMenuButton = new JButton("Back to Main Menu");
		mainMenuButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				controller.backToMainMenu();
			}
		});
		final JButton gameButton = new JButton("Start game!");
		gameButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				if(checkCustomBox.getState()) {
					controllerSettings.setCustomList();
				}
				controller.chageController(EnumFactory.Game);
			}
		});
		final GridBagConstraints cSouth = new GridBagConstraints();
		cSouth.fill = GridBagConstraints.HORIZONTAL;
		cSouth.anchor = GridBagConstraints.EAST;
		cSouth.gridx = 0;
		cSouth.gridy = 0;
		sPanel.add(mainMenuButton, cSouth);
		cSouth.anchor = GridBagConstraints.WEST;
		cSouth.gridx++;
		sPanel.add(gameButton, cSouth);
		
		this.add(cPanel, BorderLayout.CENTER);
		this.add(sPanel, BorderLayout.SOUTH);
	}

	@Override
	public void backMainMenu() {
		this.controllerSettings.backToMainMenu();
	}

}
