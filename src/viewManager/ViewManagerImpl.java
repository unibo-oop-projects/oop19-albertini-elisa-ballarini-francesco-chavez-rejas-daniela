package viewManager;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.beans.PropertyVetoException;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import utility.Utils;
import view.View;
import view.ViewMainMenuImpl;

class panel extends JPanel{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public void paintComponent(final Graphics g) {
    	
		Image img = new ImageIcon(this.getClass().getResource(Utils.getMediaPath() + "backgroundStartGUI1.jpg")).getImage();
//		Image imgTitle = new ImageIcon(this.getClass().getResource(Utils.getMediaPath() + "TetrisLogo.png")).getImage();
		g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this);

//		g.drawImage(imgTitle, this.getWidth() / HORIZONTAL_TITLE_RATIO, this.getHeight() / UPPER_TITLE_SPACE_RATIO,
//				this.getWidth() * (HORIZONTAL_TITLE_RATIO - 2) / HORIZONTAL_TITLE_RATIO,
//				this.getHeight() / TITLE_HEIGHT_RATIO, this);
	}

//
//    private void setBackgroundAndBorder(final JButton button) {
//        button.setBackground(Color.CYAN);
//        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
//        button.setForeground(Color.WHITE);
//    }
	
}

public class ViewManagerImpl implements ViewManager {
	
	private static final int SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width;
	private static final int SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height;

	
	private JFrame frame;
	private JDesktopPane desktop;
	private JInternalFrame background;
//	private View currentView;
	
	public ViewManagerImpl() {
		this.frame = new JFrame();
		this.frame.setSize(SCREEN_WIDTH*3/5, SCREEN_HEIGHT*4/5);
        this.frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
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
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        this.background.setEnabled(false);
        final BasicInternalFrameUI basicInternalFrameUI = ((BasicInternalFrameUI) this.background.getUI());
        basicInternalFrameUI.setNorthPane(null);
        this.background.setBorder(null);
        this.background.setVisible(true);
        final View main = new ViewMainMenuImpl();
        setView(main);
        this.frame.setVisible(true);
//		this.frame.setContentPane((Container) this.currentView);
//		this.frame.add(this.background, BorderLayout.CENTER);
//		
		
	}

	@Override
	public void setView(View view) {
		//TODO resize view before change this JPanel
		this.background.setContentPane((Container) view);
//		this.currentView = view;
	}
	
	private View resizePanel(View view) {
		
		//TODO setSize;
		
		return view;
		
	}

}
