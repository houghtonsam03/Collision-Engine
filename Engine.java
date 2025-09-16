import java.awt.event.*;
import java.util.*;

public class Engine implements WindowListener{
    private int engineWidth;
    private int engineHeight;
    private Window window;
    private Environment environment;
    private ArrayList<Element> elements = new ArrayList<Element>();
    private Boolean running = true;
    static int ballDiameter = 26;
    static int FPS = 80;
    public Engine() throws InterruptedException{
        window = new Window(); window.addWindowListener(this);
        engineWidth = window.getWidth(); engineHeight = window.getHeight();
        environment = new Environment(engineWidth, engineHeight); environment.setElements(elements);
        addMultipleBalls(90);
        setElements();
        window.update();
        run();
    }
    private void addMultipleBalls(int amount) {
        for (int i=0;i<amount;i++) {
            add(i*ballDiameter,i*ballDiameter, 0, ballDiameter, ballDiameter);
        }
    }
    private void add(int x,int y,int type,int width,int height) {
        Element element = new Element(new double[]{x,y},new double[]{x/ballDiameter,-y/ballDiameter}, width, height, type);
        elements.add(element);
    }
    private void setElements() {
        window.reset();
        for (Element element : elements) {
            double[] pos = element.getPos();
            int[] size = element.getSize();
            window.addElement((int)Math.round(pos[0]),(int)Math.round(pos[1]), size[0], size[1], element.getType());
        }
    }
    private void update() {
        for (int i=0;i<elements.size();i++) {
            double[] pos = elements.get(i).getPos();
            window.updateElement((int)Math.round(pos[0]),(int)Math.round(pos[1]), i);
        }
        window.update();
    }
    private void run() throws InterruptedException {
        int counter = 0;
        long time = System.nanoTime();
        long sleep = 1000/FPS;
        while (running) {
            Thread.sleep(sleep);
            counter++;
            environment.run();
            // System.out.println(Print());
            if (System.nanoTime()-time >= 1e9) {
                time = System.nanoTime();
                System.out.println("FPS: "+counter);
                sleep = Math.round(sleep*((double)counter)/((double)FPS));
                counter = 0;
            } 
            update();
        }
    }
    public String Print() {
        String s = "";
        for (Element el : elements) {
            s += el.Print()+" ";
        }
        return s;
    }
    @Override
    public void windowOpened(WindowEvent e) {}
    @Override
    public void windowClosing(WindowEvent e) {
        running = false;
    }
    @Override
    public void windowClosed(WindowEvent e) {}
    @Override
    public void windowIconified(WindowEvent e) {}
    @Override
    public void windowDeiconified(WindowEvent e) {}
    @Override
    public void windowActivated(WindowEvent e) {}
    @Override
    public void windowDeactivated(WindowEvent e) {}
}
