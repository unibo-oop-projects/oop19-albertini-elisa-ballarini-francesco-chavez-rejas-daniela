package viewManager;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.beans.PropertyVetoException;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import view.View;

public class ViewManagerImpl implements ViewManager {
	
	private static final int SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width;
	private static final int SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height;

	
	private final JFrame frame;
	private JDesktopPane desktop;
	private JInternalFrame background;
	
	public ViewManagerImpl() {
		this.frame = new JFrame();
		this.frame.setSize(SCREEN_WIDTH*3/5, SCREEN_HEIGHT*4/5);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setLocationRelativeTo(null);
		this.frame.setLayout(new BorderLayout());
		this.desktop = new JDesktopPane();
        this.frame.setContentPane(this.desktop);
        this.desktop.setDragMode(JDesktopPane.OUTLINE_DRAG_MODE);
        this.background = new JInternalFrame("", false, false, false);
        this.frame.getContentPane().add(this.background);
        try {
			this.background.setMaximum(true);
		} catch (PropertyVetoException e) {
			System.out.println("JInterna Frame have to be the same size of the JFrame.");
			e.printStackTrace();
		}
        this.background.setEnabled(false);
        final BasicInternalFrameUI basicInternalFrameUI = ((BasicInternalFrameUI) this.background.getUI());
        basicInternalFrameUI.setNorthPane(null);
        this.background.setBorder(null);
        this.background.setVisible(true);
        this.frame.setVisible(true);	
	}

	@Override
	public void setView(final View view) {
		//TODO resize view before change this JPanel
		view.setDimension(this.frame.getSize());
		this.background.setContentPane(view.getMainPanel());
		this.background.getContentPane().setFocusable(true);
		this.background.getContentPane().requestFocusInWindow();
		
	}

//	private View resizePanel(View view) {
//		
//		//TODO setSize;
//		
//		return view;
//		
//	}

}
