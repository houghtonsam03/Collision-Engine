public class Element {
    private int elementType;
    private int elementWidth;
    private int elementHeight;
    private double[] position;
    private double[] velocity;
    public Element(double[] pos,double[] v,int width,int height,int type) {
        position = pos;
        velocity = v;
        elementWidth = width;
        elementHeight = height;
        elementType = type;
    }
    void update(double[] pos,double[] vel) {
        position = pos;
        velocity = vel;
    }
    public double[] getPos() {
        return new double[]{position[0],position[1]};
    }
    public double[] getVel() {
        return new double[]{velocity[0],velocity[1]};
    }
    public int[] getSize() {
        return new int[]{elementWidth,elementHeight};
    }
    public int getType() {
        return elementType;
    }
    public String Print() {
        String s = "{";
        double[] pos = getPos();
        s += "x="; s+= String.valueOf(pos[0]); s+= ", y="; s+= String.valueOf(pos[1]); s+= ", ";
        double[] vel = getVel();
        s += "vx=";s+= String.valueOf(vel[0]); s+= ", vy=";s+= String.valueOf(vel[1]); s+= ", "; 
        int[] size = getSize();
        s += "w="; s+= String.valueOf(size[0]);s+= ", h="; s+= String.valueOf(size[1]);s+= ", ";
        s += "type="; s+= String.valueOf(getType()); s += "}";
        return s;
    }
}
