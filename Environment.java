import java.util.*;

public class Environment {
    int[] roomSize;
    ArrayList<Element> elements;
    double[] acceleration = new double[]{0,1};
    double drag = 1/2;
    double elasticity = 0.7;
    double friction = 0.995;
    Environment(int width,int height) {
        roomSize = new int[]{width,height};
    }
    public int[] getSize() {
        return roomSize;
    }
    public void addElement(Element element) {
        elements.add(element);
    }
    public void run() {
        for (Element o : elements) {
            gravity(o);
        }
    }
    private void gravity(Element element) {
        double[] pos = element.getPos();
        double[] vel = element.getVel();
        int[] size = element.getSize();
        double[] nextPos = new double[]{pos[0]+vel[0],pos[1]+vel[1]};
        for (int i=0;i<pos.length;i++) {
            if (isInBounds(pos[i], roomSize[i],size[i]) && !isInBounds(nextPos[i], roomSize[i], size[i])) {
                double[] ret = Bounce(nextPos[i],vel[i],roomSize[i],size[i]);
                nextPos[i] = ret[0];
                vel[i] = ret[1];
                // System.out.println("BOUNCE");
            }
        }
        if ((isInBounds(pos[1], roomSize[1], size[1]) || pos[1] == 0) && isInBounds(nextPos[1],roomSize[1],size[1]) || nextPos[1] == 0) {
            // System.out.println("FALLING");
            vel[1] += acceleration[1];
        }
        if (isOnBounds(pos[1], roomSize[1], size[1]) && isOnBounds(nextPos[1], roomSize[1], size[1])) {
            vel[0] = vel[0]*friction;
            // System.out.println("FRICTION");
        }
        pos[0] = nextPos[0]; pos[1] = nextPos[1];
        element.update(nextPos,vel);
    }
    private Boolean isInBounds(double pos,int roomSize, int size) {
        return !(pos < 0 || pos > roomSize-size || isOnBounds(pos, roomSize, size));
    }
    private Boolean isOnBounds(double pos, int roomSize,int size) {
        return (pos == 0 || pos == roomSize-size);
    }
    private double[] Bounce(double nextPos,double vel,int roomSize,int size) {
        double returnPos = nextPos;
        double returnVel = vel;
        if (nextPos < 0 ) {
            returnPos = 0;
            returnVel = vel*(-elasticity)+Math.max(vel*elasticity,-1);
        } else if (nextPos > roomSize-size) {
            returnPos = roomSize-size;
            returnVel = vel*(-elasticity)+Math.min(vel*elasticity,1);
        }
        return new double[]{returnPos,returnVel};
    }
    public void setElements(ArrayList<Element> el) {
        elements = el;
    }
    public String Print() {
        String s = "";
        for (Element el : elements) {
            s += el.Print()+" ";
        }
        return s;
    }
}
