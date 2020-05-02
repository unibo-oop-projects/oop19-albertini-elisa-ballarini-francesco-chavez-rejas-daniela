package view;

import java.awt.Dimension;

import javax.swing.JPanel;

public interface View {
		
	JPanel getMainPanel();
	
	void setDimension(Dimension frameDimension);
	
	void initView();
}
