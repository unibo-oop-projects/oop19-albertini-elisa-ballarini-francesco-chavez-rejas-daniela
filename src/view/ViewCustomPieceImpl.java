package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import controller.ControllerCustomPiece;
import pair.Pair;
import utility.Utils;

public class ViewCustomPieceImpl extends JPanel implements ViewCustomPiece {
	
	private ControllerCustomPiece controller;
	
	private static final long serialVersionUID = 1L;
	private static final Color DEFAULT_COLOR_GRID = Color.WHITE;
	private static final Color DEFAULT_COLOR = Color.PINK;
	private static final int SIZEGRID = 4;
	private Map<JButton,Pair<Integer, Integer>> squares;
	private JLabel labelColor;
	
	public ViewCustomPieceImpl(ControllerCustomPiece newController) {
		this.controller = newController;
		this.squares = new HashMap<>();
		this.setOpaque(false);
		setLayout(new BorderLayout(SIZEGRID, SIZEGRID));
		
		final JPanel pCentre = new JPanel(new BorderLayout());
		pCentre.setOpaque(false);
		final JPanel buttons = new JPanel();
		buttons.setOpaque(false);
		buttons.setLayout(new java.awt.GridLayout(SIZEGRID, SIZEGRID , 0, 0));
		for(int i = 0; i < SIZEGRID ; i++) {
			for (int j = 0; j < SIZEGRID; j++) {
				JButton jb = new JButton();
				Pair<Integer,Integer> pair = new Pair<>(i,j);
				jb.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						controller.hit(pair);
						draw();
					}
				});
				this.squares.put(jb,pair);
				buttons.add(jb);
			}
		}
		pCentre.add(buttons, BorderLayout.CENTER);
		final JPanel pEastInternal = new JPanel(new GridBagLayout ()); // Griglia flessibile 
		pEastInternal.setOpaque(false);
//		pEastInternal.setBorder(new TitledBorder("GridBagLayout"));
		final GridBagConstraints cnst = new GridBagConstraints(); // 1-a riga
		cnst.gridy = 0;
		cnst.insets = new Insets(3, 3, 3, 3);// spazio attorno al comp.
		cnst.fill = GridBagConstraints.BOTH;
		Component glueArea = Box.createGlue();
		pEastInternal.add(glueArea, cnst);
		cnst.gridy++;
		Component rigidVerticaArea = Box.createRigidArea(new Dimension(20, 20));
		pEastInternal.add(rigidVerticaArea, cnst);
		cnst.gridy++;
		final JLabel colorLabel = new JLabel("Current color choice");
		colorLabel.setFont(new Font(Font.SANS_SERIF, Font.ITALIC|Font.BOLD, 15));
		pEastInternal.add(colorLabel, cnst);
		cnst.gridy++;
		this.labelColor= new JLabel("color");
		this.labelColor.setForeground(DEFAULT_COLOR);
		this.labelColor.setBackground(DEFAULT_COLOR);
		this.labelColor.setSize(colorLabel.getWidth(), colorLabel.getHeight()*1000);
		this.labelColor.setOpaque(true);
//		this.canvas = new Canvas();
//		this.canvas.setBackground(DEFAULT_COLOR);
		pEastInternal.add(this.labelColor, cnst);
		cnst.gridy++;
//		JTextArea colorArea = new JTextArea("hei");
//		colorArea.setSize(new Dimension(this.squares.keySet().stream().findFirst().get().getSize()));
//		colorArea.setBackground(DEFAULT_COLOR);
//		colorArea.setVisible(true);
//		colorArea.setOpaque(true);
//		pEastInternal.add(colorArea, cnst);
//		cnst.gridy++;
		Component rigidVerticaArea2 = Box.createRigidArea(new Dimension(20, 30));
		pEastInternal.add(rigidVerticaArea2, cnst);
		cnst.gridy++;
		final JButton colorButton = new JButton("COLOR");
		colorButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Color changeColor = labelColor.getBackground();
				Color c = JColorChooser.showDialog(null, "Choose your color", DEFAULT_COLOR);
				if (c != null) {
					changeColor = new Color(c.getRGB());
				} else {
					JOptionPane.showMessageDialog(buttons, "No color picked...\n" + "Kept the previus color",
							"No color picked", JOptionPane.ERROR_MESSAGE);
				}
				labelColor.setForeground(changeColor);
				labelColor.setBackground(changeColor);
				controller.setCurrentColor(changeColor);
				draw();
			}
		});
		pEastInternal.add(colorButton, cnst); // prossima riga
		cnst.gridy++;
		final JButton saveButton = new JButton("SAVE");
		saveButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
//				try {
//					controller.saveAttempt();
//				}catch (IllegalComponentStateException componentException) {
//					JOptionPane.showMessageDialog(buttons, "This type of piece can not be saved. NB:Diagonals are not allowed!", 
//							"Illegal type of piece", JOptionPane.ERROR_MESSAGE);
//				}
				controller.saveAttempt();
			}
		});
		pEastInternal.add(saveButton, cnst);
		cnst.gridy++;
		JButton clearButton = new JButton("RESET");
		clearButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				controller.clearData();
				start();
			}
		});
		pEastInternal.add(clearButton, cnst);
		cnst.gridy++;
		JButton backButton = new JButton("BACK TO MAIN MENU");
		backButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int choice = JOptionPane.showConfirmDialog(null, "Come back to main menu?", "Main Menu", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
				if(choice == 0) {
					controller.backToMainMenu();
				}
			}
		});
		pEastInternal.add(backButton, cnst);
		final JPanel pEast = new JPanel(new FlowLayout());
//		pEast.setBorder(new TitledBorder("FlowLayout"));
		pEast.add(pEastInternal);
		pCentre.add(pEast, BorderLayout.EAST);
		add(pCentre, BorderLayout.CENTER);
		
		Component rigidArea = Box.createRigidArea(new Dimension(20, 20));
		add(rigidArea, BorderLayout.NORTH);

		Component rigidArea_1 = Box.createRigidArea(new Dimension(20, 20));
		add(rigidArea_1, BorderLayout.SOUTH);

		Component rigidArea_2 = Box.createRigidArea(new Dimension(20, 20));
		add(rigidArea_2, BorderLayout.WEST);

		Component rigidArea_3 = Box.createRigidArea(new Dimension(20, 20));
		add(rigidArea_3, BorderLayout.EAST);
		
		draw();
	}
	
	
	@Override
	public void backMainMenu() {
		this.controller.backToMainMenu();
	}

	@Override
	public void start() {
		this.labelColor.setBackground(DEFAULT_COLOR);
		this.labelColor.setForeground(DEFAULT_COLOR);
		this.squares.keySet().stream().forEach(b -> b.setBackground(DEFAULT_COLOR_GRID));
	}

	@Override
	public void incorrectTypePiece() {
		JOptionPane.showMessageDialog(this, "This type of piece can not be saved.\n" + "NB:Diagonals are not allowed!",
				"Illegal type of piece", JOptionPane.ERROR_MESSAGE);
	}

	@Override
	public void alreayOnCustomPieceList() {
		JOptionPane.showMessageDialog(this, "This type of piece is already\n" + " on custom piece list.",
				"Already present", JOptionPane.ERROR_MESSAGE);
	}

	@Override
	public void savedPiece() {
		JOptionPane.showMessageDialog(this, "Your custom piece has been saved.", "Saved", JOptionPane.PLAIN_MESSAGE);
	}
	
	private void draw() {
		this.squares.keySet().forEach(button -> button.setBackground(DEFAULT_COLOR_GRID));
		this.squares.entrySet().stream()
								.filter(line -> controller.getSquares().contains(line.getValue()))
								.forEach(square -> square.getKey().setBackground(this.labelColor.getBackground()));
	}
	
	public void paintComponent(final Graphics g) {
    	
		Image img = new ImageIcon(this.getClass().getResource(Utils.getMediaPath() + "backgroundStartGUI1.jpg")).getImage();
		g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this);

	}

}
