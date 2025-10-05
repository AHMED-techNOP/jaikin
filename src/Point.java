package src;

public class Point {
    float x, y;
    
    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }
}
