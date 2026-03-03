import javax.swing.*;
import java.awt.*;

public class LabelDemo1 extends JFrame {

    public LabelDemo1() {
        setTitle("LabelDemo");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        ImageIcon originalIcon = new ImageIcon("cat.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        Icon catIcon = new ImageIcon(scaledImage);

        JLabel label1 = new JLabel("label1", catIcon, JLabel.LEFT);
        label1.setBounds(30, 150, 150, 80);
        add(label1);

        JLabel label2 = new JLabel("label2", catIcon, JLabel.RIGHT);
        label2.setBounds(220, 150, 150, 80);
        add(label2);

        JLabel label3 = new JLabel("label3", catIcon, JLabel.LEFT);
        label3.setVerticalTextPosition(JLabel.BOTTOM);
        label3.setHorizontalTextPosition(JLabel.CENTER);
        label3.setBounds(30, 350, 150, 100);
        add(label3);

        JLabel label4 = new JLabel("label4", catIcon, JLabel.RIGHT);
        label4.setVerticalTextPosition(JLabel.BOTTOM);
        label4.setHorizontalTextPosition(JLabel.CENTER);
        label4.setBounds(220, 350, 150, 100);
        add(label4);

        JLabel label5 = new JLabel("label5", catIcon, JLabel.LEFT);
        label5.setVerticalTextPosition(JLabel.BOTTOM);
        label5.setHorizontalTextPosition(JLabel.CENTER);
        label5.setBounds(30, 530, 150, 100);
        add(label5);

        setVisible(true);
    }

    public static void main(String[] args) {
        new LabelDemo1();
    }
}
