package src;

import java.util.ArrayList;
import java.util.List;

public class Chaikin {
    public static List<Point> chaikin(List<Point> points) {
        if (points.size() < 3) {
            return new ArrayList<>(points);
        }
        
        List<Point> a = new ArrayList<>();
        a.add(new Point(points.get(0)));
        
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            
            Point q = new Point(
                p1.x * 0.75f + p2.x * 0.25f,
                p1.y * 0.75f + p2.y * 0.25f
            );
            
            Point r = new Point(
                p1.x * 0.25f + p2.x * 0.75f,
                p1.y * 0.25f + p2.y * 0.75f
            );
            
            a.add(q);
            a.add(r);
        }
        
        a.add(new Point(points.get(points.size() - 1)));
        return a;
    }
}
