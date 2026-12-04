import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Stage extends JFrame {

    public Stage() {
        setTitle("Simple Graphics");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);
    }

    public void ShowQuestion(){

        JFrame f;
        JLabel l;

        f = new JFrame("Question Number: ");

        l = new JLabel("panel label");

        JPanel p = new JPanel();
        p.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        // Adding buttons and textfield to panel
        // using add() method
        c.fill = GridBagConstraints.HORIZONTAL;
	    c.gridx = 0;
	    c.gridy = 0;
        c.gridwidth = 2;
        p.add(l, c);
        c.gridwidth = 1;
        JButton b = new JButton("Button 1");
	    c.fill = GridBagConstraints.HORIZONTAL;
	    c.gridx = 0;
	    c.gridy = 1;
	    p.add(b, c);
        JButton b1 = new JButton("Button 2");
	    c.fill = GridBagConstraints.HORIZONTAL;
	    c.gridx = 1;
	    c.gridy = 1;
	    p.add(b1, c);
        JButton b2 = new JButton("Button 3");
	    c.fill = GridBagConstraints.HORIZONTAL;
	    c.gridx = 0;
	    c.gridy = 2;
	    p.add(b2, c);
        JButton b3 = new JButton("Button 4");
	    c.fill = GridBagConstraints.HORIZONTAL;
	    c.gridx = 1;
	    c.gridy = 2;
	    p.add(b3, c);
        // setbackground o
        // setbackground of panel
        p.setBackground(Color.red);

        // Adding panel to frame
        f.add(p);

        // Setting the size of frame
        f.setSize(300, 300);

        f.setVisible(true);
    }

    public void playVideo(String filePath) {
    ImageIcon gif = new ImageIcon(filePath);

    JPanel video = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(gif.getImage(), 0, 0, getWidth(), getHeight(), this);
        }
    };

    setContentPane(video);
    revalidate();
    repaint();
}
}
