package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Department extends JFrame implements ActionListener  {


    JTable table;
    JButton back;
    Department(){

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);


        JLabel lbl1=new JLabel("Department");
        lbl1.setBounds(180,10,100,20);
        add(lbl1);

        JLabel lbl2=new JLabel("Budget");
        lbl2.setBounds(420,10,100,20);
        add(lbl2);


        table=new JTable();
        table.setBounds(0,50,700,350);
        add(table);

        try{
            Conn c=new Conn();
            Connection conn=c.getConnection();

            String query ="SELECT * FROM department";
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
        back.setBounds(280,400,120,30);
        back.addActionListener(this);
        add(back);


        setBounds(400,200,700,600);
        setVisible(true);


    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Reception();

        }

    }
    public static void main(String Arsg[]){
        new Department();
    }
}


