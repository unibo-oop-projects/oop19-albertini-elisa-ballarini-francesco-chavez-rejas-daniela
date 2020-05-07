package gamegraphics;

import java.awt.*;
import javax.swing.*;

public class MyFrame extends JFrame {
    private static final long serialVersionUID = 416455065450192756L;
    private final JPanel jp;

    public MyFrame(final String title, final LayoutManager lm) {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(320, 200);

        this.jp = new JPanel(lm);
        this.getContentPane().add(this.jp);
    }

    public JPanel getMainPanel() {
        return this.jp;
    }
}