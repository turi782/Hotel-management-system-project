package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.Date.*;
import java.awt.event.*;

public class Checkout extends JFrame implements ActionListener{
    JButton checkout,back;
    Choice ccustomer;
    JLabel lblroomnumber,lblcheckintime,lblcheckouttime;

    Checkout() {
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel text = new JLabel("CheckOut");
        text.setBounds(100, 20, 100, 30);
        text.setFont(new Font("Tohama", Font.PLAIN, 20));
        text.setForeground(Color.BLUE);
        add(text);

        JLabel lblid = new JLabel("Customer Id");
        lblid.setBounds(30, 80, 100, 30);
        add(lblid);

        ccustomer = new Choice();
        ccustomer.setBounds(200, 80, 150, 25);
        add(ccustomer);


        JLabel lblroom = new JLabel("Room Number");
        lblroom.setBounds(30, 130, 100, 30);
        add(lblroom);

        lblroomnumber = new JLabel();
        lblroomnumber.setBounds(150, 130, 100, 30);
        add( lblroomnumber);

        JLabel lblcheckin = new JLabel("Checkin Time");
        lblcheckin.setBounds(30, 180, 100, 30);
        add(lblcheckin);

        lblcheckintime = new JLabel();
        lblcheckintime.setBounds(150, 180, 100, 30);
        add(lblcheckintime);

        JLabel lblcheckout = new JLabel("Checkout Time");
        lblcheckout.setBounds(30, 230, 100, 30);
        add(lblcheckout);

        Date date=new Date();
        lblcheckouttime = new JLabel(""+date);
        lblcheckouttime.setBounds(150, 230, 150, 30);
        add( lblcheckouttime);

        checkout=new JButton("Checkout");
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.setBounds(30,280,120,30);
        checkout.addActionListener(this);
        add(checkout);

        back=new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(170,280,120,30);
        back.addActionListener(this);
        add(back);

        try {
            Conn c=new Conn();
            Connection conn = c.getConnection();
            String query = " select * from customer ";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                ccustomer.add(rs.getString("number"));
                lblroomnumber.setText(rs.getString("room"));
                lblcheckintime.setText(rs.getString("checktime"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/sixth.jpg"));
        Image i5 = i4.getImage().getScaledInstance(400, 250, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(360, 50, 400, 250);
        add(image);


        setBounds(200, 100, 800, 400);
            setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==checkout){

            String query5 = ("DELETE FROM customer WHERE number = '"+ccustomer.getSelectedItem()+"'");
            String query6 = ("UPDATE room SET availability = 'Available' WHERE roomnumber = '"+lblroomnumber.getText()+"'");

            try{
                Conn c = new Conn();
                Connection conn = c.getConnection();

                PreparedStatement pst = conn.prepareStatement(query5);
                pst.executeUpdate();

                PreparedStatement pst1 = conn.prepareStatement(query6);
                pst1.executeUpdate();

                JOptionPane.showMessageDialog(null, "customer has been checked out successfully");
                setVisible(false);
                new Reception();

            }catch(Exception e){
                e.printStackTrace();
            }

        }else {
            setVisible(false);
            new Reception();
        }
    }
    public static void main(String Args[]){
      new  Checkout();

    }
}
