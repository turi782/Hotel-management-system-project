package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class HotelSystemManagment extends JFrame implements ActionListener {
    HotelSystemManagment() {
        setSize(1360, 600);
        setLocation(0, 0);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1360, 600);
        add(image);

        JLabel text = new JLabel("Hotel Managment System");
        text.setBounds(20, 430, 1000, 90);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("serif", Font.PLAIN, 70));
        image.add(text);

        JButton next = new JButton("Next");
        next.setBounds(1150, 450, 110, 50);
        next.setBackground(Color.white);
        next.setForeground(Color.BLACK);
        next.addActionListener(this);
        next.setFont(new Font("serif", Font.PLAIN, 28));
        image.add(next);


        setVisible(true);
    }

        public void actionPerformed(ActionEvent ae){
            setVisible(false);
            new Login();

        }

    public static void main(String Args[]){
         new HotelSystemManagment();
    }
}
