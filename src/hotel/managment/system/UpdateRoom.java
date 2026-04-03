package hotel.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateRoom extends JFrame implements ActionListener {

    Choice ccustomer;
    TextField tfroom,tfavailable,tfstatus,tfpaid,tfpaiding;
    JButton check,update,back;

    UpdateRoom(){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text =new JLabel("Update Room Status");
        text.setFont(new Font("Tahoma",Font.PLAIN,20));
        text.setForeground(Color.BLUE);
        text.setBounds(90,20,200,30);
        add(text);

        JLabel id=new JLabel("Customer id");
        id.setBounds(30,80,100,20);
        add(id);

        ccustomer=new Choice();
        ccustomer.setBounds(200,80,150,25);
        add(ccustomer);

        try {
            Conn c=new Conn();
            Connection conn = c.getConnection();
            String query = " select * from customer ";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs= pst.executeQuery();
            while(rs.next()){
                ccustomer.add(rs.getString("number"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel lblroom=new JLabel("Room Number");
        lblroom.setBounds(30,130,100,20);
        add(lblroom);

        tfroom = new TextField();
        tfroom.setBounds(200,130,150,25);
        add(tfroom);

        JLabel lblavailability=new JLabel("Availability");
        lblavailability.setBounds(30,180,100,20);
        add(lblavailability);

        tfavailable = new TextField();
        tfavailable.setBounds(200,180,150,25);
        add(tfavailable);

        JLabel lblstatus=new JLabel("Cleaning Status");
        lblstatus.setBounds(30,230,100,20);
        add(lblstatus);

        tfstatus = new TextField();
        tfstatus.setBounds(200,230,150,25);
        add(tfstatus);


        check = new JButton("Chack");
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        check.setBounds(30,300,100,30);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(150,300,100,30);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(270,300,100,30);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/seventh.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(400,50,500,300);
        add(image);


        setBounds(200,100,980,450);
        setVisible(true);


    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==check){
            String id = ccustomer.getSelectedItem();
            String query = "SELECT * FROM customer WHERE number = '"+id+"'";

            try{
                Conn c = new Conn();
                Connection conn = c.getConnection();
                PreparedStatement pst = conn.prepareStatement(query);
                ResultSet rs = pst.executeQuery(query);

                while(rs.next()){
                    tfroom.setText(rs.getString("room"));
                }
                String query1 = "SELECT * FROM room WHERE roomnumber = '"+tfroom.getText()+"'";
                PreparedStatement pst1 = conn.prepareStatement(query1);
                ResultSet rs1 = pst1.executeQuery(query1);
                while (rs1.next()){
                    tfavailable.setText(rs1.getString("availability"));
                    tfstatus.setText(rs1.getString("cleaning_status"));
                }

            }catch (Exception e){
                e.printStackTrace();
            }

        } else if (ae.getSource()==update){
            String number = ccustomer.getSelectedItem();
            String room = tfroom.getText();
            String available = tfavailable.getName();
            String status = tfstatus.getName();

            try{
                Conn c = new Conn();
                Connection conn = c.getConnection();

                String query2 = "UPDATE room SET availability = '"+available+"', cleaning_status = '"+status+"' WHERE roomnumber = '"+room+"' ";
                PreparedStatement pst2 = conn.prepareStatement(query2);
                pst2.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data Updated Successfully");
                setVisible(false);
                new Reception();


            }catch (Exception e){
                e.printStackTrace();
            }


        }else {
            setVisible(false);
            new Reception();


        }

    }

    public static void main(String Args[]){
        new UpdateRoom();
    }
}


