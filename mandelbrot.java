import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class Mandelbrot extends JPanel {
    private double zoom = 200, offsetX = -2.5, offsetY = -1.5;
    private final int MAX_ITER = 100;

    public Mandelbrot() {
        setPreferredSize(new Dimension(800, 600));
        addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                double x = (e.getX() - 400) / zoom + offsetX;
                double y = (e.getY() - 300) / zoom + offsetY;
                zoom *= 2;
                offsetX = x - 400 / zoom;
                offsetY = y - 300 / zoom;
                repaint();
            }
        });
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage img = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        for (int px = 0; px < getWidth(); px++) {
            for (int py = 0; py < getHeight(); py++) {
                double x = (px - getWidth()/2) / zoom + offsetX;
                double y = (py - getHeight()/2) / zoom + offsetY;
                int iter = mandelbrot(x, y);
                img.setRGB(px, py, Color.HSBtoRGB(iter / 256f, 1, iter < MAX_ITER ? 1 : 0));
            }
        }
        g.drawImage(img, 0, 0, null);
    }

    private int mandelbrot(double zx, double zy) {
        double x = 0, y = 0;
        int iter = 0;
        while (x*x + y*y <= 4 && iter < MAX_ITER) {
            double xt = x*x - y*y + zx;
            y = 2*x*y + zy;
            x = xt;
            iter++;
        }
        return iter;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mandelbrot Set");
        frame.add(new Mandelbrot());
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
