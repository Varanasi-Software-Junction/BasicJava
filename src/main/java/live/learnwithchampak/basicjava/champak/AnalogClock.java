package live.learnwithchampak.basicjava.champak;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class AnalogClock extends JFrame {

    MyPanel p;

    public AnalogClock() {
        p = new MyPanel();
        setContentPane(p);
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        AnalogClock gt = new AnalogClock();
        gt.setVisible(true);
        gt.p.start();
    }
//*****************

    class MyPanel extends JPanel {

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            setBackground(Color.RED);
        }

        public void start() {
            ClockThread sec = new ClockThread(6, 1, Color.WHITE, Color.RED);
            sec.start();
            ClockThread min = new ClockThread(6 / 60.0, 2 / 3.0, Color.WHITE, Color.GREEN);
            ClockThread hr = new ClockThread(6 / (double) (60 * 60), 1 / 2.0, Color.WHITE, Color.BLUE);
            hr.start();
            min.start();
        }

        class ClockThread extends Thread {

            private double da;
            double mf;
            private Color back, draw;

            public ClockThread(double da, double mf, Color back, Color draw) {
                this.back = back;
                this.da = da;
                this.draw = draw;
                this.mf = mf;
            }

            public void run() {
                double angle = -90;
                while (true)
try {
                    Graphics g = p.getGraphics();
                    Dimension d = p.getSize();
                    int cx = d.width / 2;
                    int cy = d.height / 2;
                    double radius = mf * Math.min(cx, cy);
                    int a = (int) Math.round(radius * Math.sin((angle * Math.PI) / 180));
                    int b = (int) Math.round(radius * Math.cos((angle * Math.PI) / 180));
                    g.setColor(Color.WHITE);
                    g.fillOval(0, 0, d.width, d.height);
                    g.setColor(Color.BLACK);
                    g.fillOval(d.width / 2 - 4, d.height / 2 - 4, 10, 10);
                    angle = (angle + da);
                    if (angle > 360) {
                        angle = angle - 360;
                    }
                    System.out.println("" + da);
                    g.setColor(draw);
                    g.drawLine(cx, cy, cx + b, cy + a);
                    Thread.sleep(1000);
                    g.setColor(back);
                    g.drawLine(cx, cy, cx + b, cy + a);
                } catch (Exception ex) {
                    System.out.println(ex);
                }
            }
        }
    }

}
