package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame implements ActionListener{
    JTable table;
    JButton back;
    ManagerInfo(){

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);


        JLabel lbl1=new JLabel("Name");
        lbl1.setBounds(40,10,100,20);
        add(lbl1);

        JLabel lbl2=new JLabel("Age");
        lbl2.setBounds(170,10,100,20);
        add(lbl2);

        JLabel lbl3=new JLabel("Gender");
        lbl3.setBounds(290,10,100,20);
        add(lbl3);

        JLabel lbl4=new JLabel("Job");
        lbl4.setBounds(400,10,100,20);
        add(lbl4);

        JLabel lbl5=new JLabel("Salary");
        lbl5.setBounds(510,10,100,20);
        add(lbl5);


        JLabel lbl6=new JLabel("Phone");
        lbl6.setBounds(670,10,100,20);
        add( lbl6);


        JLabel lbl7=new JLabel("Email");
        lbl7.setBounds(790,10,100,20);
        add( lbl7);



        JLabel lbl8=new JLabel("Cnic");
        lbl8.setBounds(910,10,100,20);
        add(lbl8);

        table=new JTable();
        table.setBounds(0,40,1000,400);
        add(table);

        try{
            Conn c=new Conn();
            Connection conn=c.getConnection();

            String query ="SELECT * FROM employee WHERE job ='manager'";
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
        new ManagerInfo();
    }
}


