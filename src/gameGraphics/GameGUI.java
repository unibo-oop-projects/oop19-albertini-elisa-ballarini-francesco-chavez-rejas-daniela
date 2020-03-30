package gameGraphics;

import java.awt.*;
import javax.swing.*;

public class GameGUI{
	public static void main(String[] args){
		//Gets the monitor's height and width, in order to have the same size across all monitors
		final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		final int screenHeight = (screenSize.height/5)*4;		//screenHeight is 4/5 of the real Height in order to prevent the game from being obscured by the application bar
		//final int screenWidth = screenSize.width;
		
		//Creates the Panel of the main grid
		final GridPanel tetrisPanel = new TetrisPanel(screenHeight/2, screenHeight,20,10);		//width, height, rows, columns
		tetrisPanel.setPreferredSize(new Dimension(screenHeight/2, screenHeight));
		
		//Creates the Panel that will contain all the sidebar's elements
		final JPanel sidebar = new JPanel();
		sidebar.setLayout(new FlowLayout(FlowLayout.CENTER, 0, screenHeight/15));		//screenHeight/15 is the vertical span between components in the sidebar
		sidebar.setPreferredSize(new Dimension(screenHeight/3, screenHeight));
		
		//Creates the Panel for the preview box
		final GridPanel preview = new BoxPanel(screenHeight/4, screenHeight/4,4,4);		//width, height, rows, columns
		preview.setPreferredSize(new Dimension(screenHeight/4, screenHeight/4));
		//preview.setBorder(new TitledBorder("Next Piece"));
		sidebar.add(preview);
		
		//Creates the Panel for the holdbox
		final GridPanel holdbox = new BoxPanel(screenHeight/4, screenHeight/4,4,4);		//width, height, rows, columns
		holdbox.setPreferredSize(new Dimension(screenHeight/4, screenHeight/4));
		//holdbox.setBorder(new TitledBorder("HoldBox"));
		sidebar.add(holdbox);	
		
		//Creates the main buttons (Pause, Restart, Quit)
		sidebar.add(new JButton("PAUSE"));
		sidebar.add(new JButton("RESTART"));
		sidebar.add(new JButton("BACK TO MENU"));
		
		//Creates the Panel that will contain both the main grid and the sidebar
		JPanel gamePanel = new JPanel();
		gamePanel.setLayout(new BorderLayout(0,0));
		gamePanel.add(tetrisPanel, BorderLayout.CENTER);
		gamePanel.add(sidebar, BorderLayout.EAST);
        
        //Creates the main frame that will contain the game grid and the sidebar using BorderLayout
      	final MyFrame frame = new MyFrame("Tetris2020",new BorderLayout(0,0));	
      	//frame.getMainPanel().setBorder(new TitledBorder("BorderLayout"));
		frame.add(gamePanel,BorderLayout.CENTER);
		frame.setSize(screenHeight-(screenHeight/6),screenHeight);		//TODO: Resize the frame
		frame.setResizable(false);
		frame.setVisible(true);
	}
}