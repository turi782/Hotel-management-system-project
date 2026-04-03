package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Rooms extends JFrame implements ActionListener{

    JTable table;
    JButton back;
    Rooms(){

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/eight.jpg"));
        Image i2= i1.getImage().getScaledInstance(600,600,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(500,0,600,600);
        add(image);

        JLabel lbl1=new JLabel("Roomnumber");
        lbl1.setBounds(10,10,100,20);
        add(lbl1);

        JLabel lbl2=new JLabel("Avialabity");
        lbl2.setBounds(120,10,100,20);
        add(lbl2);

        JLabel lbl3=new JLabel("Status");
        lbl3.setBounds(230,10,100,20);
        add(lbl3);

        JLabel lbl4=new JLabel("Prince");
        lbl4.setBounds(330,10,100,20);
        add(lbl4);

        JLabel lbl5=new JLabel("Bad Type");
        lbl5.setBounds(410,10,100,20);
        add(lbl5);

        table=new JTable();
        table.setBounds(0,40,500,400);
        add(table);

        try{
            Conn c=new Conn();
            Connection conn=c.getConnection();

            String query ="SELECT * FROM room";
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
        back.setBounds(200,450,120,30);
        back.addActionListener(this);
        add(back);


        setBounds(200,100,850,550);
        setVisible(true);



    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Reception();

        }

    }
    public static void main(String Arsg[]){
        new Rooms();
    }
}
