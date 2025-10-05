import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
public class Main extends JPanel {
    private static final int WIDTH = 700;
    private static final int HEIGHT = 700; 
    private List<Point> pts = new ArrayList<>();
    private List<Point> ss = new ArrayList<>();
    private boolean anim = false;
    private long lastTime = 0;
    private int steps = 0;
    
    private Timer timer;

    public Main() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
            requestFocusInWindow(); 
            if (e.getButton() == MouseEvent.BUTTON1 && !anim) {
               pts.add(new Point(e.getX(), e.getY()));
               repaint();
            }
            }
        });
        
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && pts.size() > 1 && !anim) {
                    anim = true;
                    lastTime = System.currentTimeMillis();
                    steps = 0;
                    ss = new ArrayList<>(pts);
                } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    pts.clear();
                    anim = false;
                    steps = 0;
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                }
            }
        });
        
        timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();
    }
    
    private void update() {
        if (anim && pts.size() > 2) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastTime >= 500) {
                if (steps >= 7) {
                    pts = new ArrayList<>(ss);
                    steps = 0;
                    lastTime = currentTime;
                } else {
                    lastTime = currentTime;
                    pts = Chaikin.chaikin(pts);
                    steps++;
                }
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 20));
       
        
        if (!anim) {
            g2d.setStroke(new BasicStroke(1));
            for (Point p : pts) {
                g2d.drawOval((int)(p.x - 2), (int)(p.y - 2), 4, 4);
            }
        }
        
        if (anim && pts.size() > 1) {
            g2d.setStroke(new BasicStroke(2));
            for (int i = 0; i < pts.size() - 1; i++) {
                g2d.drawLine((int)pts.get(i).x, (int)pts.get(i).y, 
                           (int)pts.get(i + 1).x, (int)pts.get(i + 1).y);
            }
            
            g2d.setStroke(new BasicStroke(1));
            for (Point p : ss) {
                g2d.drawOval((int)(p.x - 2), (int)(p.y - 2), 4, 4);
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Chaikin Curve Smoothing");
            Main panel = new Main();
            frame.add(panel);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
            panel.requestFocusInWindow();
        });
    }
}

class Point {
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

class Chaikin {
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