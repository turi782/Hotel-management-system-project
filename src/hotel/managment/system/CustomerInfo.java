package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame implements ActionListener {
    JTable table;
    JButton back;
    CustomerInfo(){

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);


        JLabel lbl1=new JLabel("Documents Type");
        lbl1.setBounds(10,10,100,20);
        add(lbl1);

        JLabel lbl2=new JLabel("Name");
        lbl2.setBounds(160,10,100,20);
        add(lbl2);

        JLabel lbl3=new JLabel("Number");
        lbl3.setBounds(290,10,100,20);
        add(lbl3);

        JLabel lbl4=new JLabel("Gender");
        lbl4.setBounds(410,10,100,20);
        add(lbl4);

        JLabel lbl5=new JLabel("Country");
        lbl5.setBounds(540,10,100,20);
        add(lbl5);


        JLabel lbl6=new JLabel("Room");
        lbl6.setBounds(640,10,100,20);
        add( lbl6);


        JLabel lbl7=new JLabel("Checktime");
        lbl7.setBounds(760,10,100,20);
        add( lbl7);



        JLabel lbl8=new JLabel("Deposit");
        lbl8.setBounds(900,10,100,20);
        add(lbl8);

        table=new JTable();
        table.setBounds(0,40,1000,400);
        add(table);

        try{
            Conn c=new Conn();
            Connection conn=c.getConnection();

            String query ="SELECT * FROM customer";
            PreparedStatement pst;
            pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));




        }catch (Exception e){
            e.printStackTrace();
        }

        back=new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(420,450,120,30);
        back.addActionListener(this);
        add(back);


        setBounds(200,100,1000,550);
        setVisible(true);


    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Reception();

        }

    }
    public static void main(String Arsg[]){
        new CustomerInfo();
    }
}


