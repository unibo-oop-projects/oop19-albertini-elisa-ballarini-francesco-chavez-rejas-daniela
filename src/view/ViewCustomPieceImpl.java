package view;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.ControllerCustomPiece;
import pair.Pair;

public class ViewCustomPieceImpl extends JPanel implements ViewCustomPiece {
	
	private ControllerCustomPiece controller;
	
	private static final long serialVersionUID = 1L;
	private static final Color DEFAULT_COLOR_GRID = Color.WHITE;
	private static final Color DEFAULT_COLOR = Color.PINK;
	private static final int SIZEGRID = 4;
	private Map<JButton,Pair<Integer, Integer>> squares;
	private Canvas canvas;
	
	public ViewCustomPieceImpl(ControllerCustomPiece newController) {
		this.controller = newController;
		this.squares = new HashMap<>();
		this.canvas = new Canvas();
		
		setLayout(new BorderLayout(SIZEGRID, SIZEGRID));
		
		final JPanel pCentre = new JPanel(new BorderLayout());
		final JPanel buttons = new JPanel();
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
//		pEastInternal.setBorder(new TitledBorder("GridBagLayout"));
		final GridBagConstraints cnst = new GridBagConstraints(); // 1-a riga
		cnst.gridy = 0;
		cnst.insets = new Insets(3, 3, 3, 3);// spazio attorno al comp.
		cnst.fill = GridBagConstraints.BOTH;
		this.canvas = new Canvas();
		this.canvas.setBackground(DEFAULT_COLOR);
		this.canvas.setEnabled(false);
		pEastInternal.add(this.canvas, cnst);
		cnst.gridy++;
		final JButton colorButton = new JButton("COLOR");
		colorButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Color c = JColorChooser.showDialog(colorButton, "Choose your color", DEFAULT_COLOR);
					controller.setCurrentColor(c);
					canvas.setBackground(c);
					draw();
				} catch (NullPointerException e1) {
					JOptionPane.showMessageDialog(buttons, "No color picked...\n"+"Restored previus color", 
							"No color picked", JOptionPane.ERROR_MESSAGE);
				}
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
		JButton clearButton = new JButton("CLEAR");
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
	}
	
	
	@Override
	public void backMainMenu() {
		this.controller.backToMainMenu();
	}

	@Override
	public void start() {
		this.canvas.setBackground(DEFAULT_COLOR);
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
								.forEach(square -> square.getKey().setBackground(this.canvas.getBackground()));
	}

}
