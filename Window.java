import java.awt.*;
import java.awt.image.*;
import java.io.File;
import java.io.IOException;
import java.util.*;

import javax.imageio.ImageIO;
import javax.swing.*;
public class Window extends JFrame{
    private JPanel panel;
    private int frameWidth = 2560;
    private int frameHeight = 1440;
    private ArrayList<JLabel> elements = new ArrayList<JLabel>();
    static ImageIcon[] types;
    Window() {
        setSize(frameWidth,frameHeight); setBackground(Color.BLACK); setUndecorated(true); setAlwaysOnTop(true);
        panel = new JPanel(); panel.setSize(getSize()); panel.setBackground(Color.BLACK); panel.setLayout(null); add(panel); 
        setTypes(); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    private void setTypes() {
        String[] paths = new String[]{"Images\\circle.png","Images\\square.png","Images\\triangle.png"};
        types = new ImageIcon[paths.length];
        for (int i=0;i<paths.length;i++) {
            BufferedImage pic = null;
            try {
                pic = ImageIO.read(new File(paths[i]));
            }
            catch (IOException e){}
            types[i] = new ImageIcon(pic);
        }
    }
    void addElement(int x,int y,int width,int height,int type) {
        JLabel element = new JLabel();
        panel.add(element); element.setLocation(x,y); elements.add(element); element.setSize(width,height);
        types[type] = new ImageIcon(types[type].getImage().getScaledInstance(element.getWidth(), element.getHeight(), Image.SCALE_SMOOTH));
        element.setIcon(types[type]);
    }
    void updateElement(int x,int y,int index) {
        elements.get(index).setLocation(x,y);
    }
    public void update() {
        panel.repaint();
    }
    public void reset() {
        panel.removeAll();
    }
    public int getWidth() {
        return frameWidth;
    }
    public int getHeight() {
        return frameHeight;
    }
}
