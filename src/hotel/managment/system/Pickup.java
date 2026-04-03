package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Pickup extends JFrame implements ActionListener{
    JTable table;
    JButton back, subimt;
    Choice cartype;


    Pickup() {

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("Pickup Service");
        text.setFont(new Font("Tohama", Font.PLAIN, 20));
        text.setBounds(400, 30, 200, 30);
        add(text);

        JLabel lblbed = new JLabel("Type of car");
        lblbed.setBounds(50, 100, 100, 20);
        add(lblbed);

        cartype= new Choice();
        cartype.setBounds(150,100,200,25);
        add(cartype);

        try{
            Conn c = new Conn();
            Connection conn = c.getConnection();

            String query = "SELECT * FROM driver ";
            PreparedStatement pst = conn.prepareStatement(query);

            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                cartype.add(rs.getString("compnay"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel lbl1 = new JLabel("Name");
        lbl1.setBounds(30, 160, 100, 20);
        add(lbl1);

        JLabel lbl2 = new JLabel("Age");
        lbl2.setBounds(200, 160, 100, 20);
        add(lbl2);

        JLabel lbl3 = new JLabel(" Gender");
        lbl3.setBounds(330, 160, 100, 20);
        add(lbl3);

        JLabel lbl4 = new JLabel("Compnay");
        lbl4.setBounds(460, 160, 100, 20);
        add(lbl4);


        JLabel lbl6 = new JLabel("Status");
        lbl6.setBounds(740, 160, 100, 20);
        add(lbl6);

        JLabel lbl7 = new JLabel("Location");
        lbl7.setBounds(890, 160, 100, 20);
        add(lbl7);

        table = new JTable();
        table.setBounds(0, 200, 1000, 300);
        add(table);

        try {
            Conn c = new Conn();
            Connection conn = c.getConnection();

            String query = "SELECT * FROM driver";
            PreparedStatement pst;
            pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));


        } catch (Exception e) {
            e.printStackTrace();
        }

        subimt = new JButton("Submit");
        subimt.setBackground(Color.BLACK);
        subimt.setForeground(Color.WHITE);
        subimt.setBounds(300, 500, 120, 30);
        subimt.addActionListener(this);
        add(subimt);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(500, 500, 120, 30);
        back.addActionListener(this);
        add(back);


        setBounds(100, 100, 1000, 600);
        setVisible(true);


    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == subimt) {
            try {
                Conn c = new Conn();
                Connection conn = c.getConnection();

                String selectedCarType = cartype.getSelectedItem();

                PreparedStatement pst;
                ResultSet rs;

                    pst = conn.prepareStatement("SELECT * FROM driver WHERE compnay = ?  ");
                    pst.setString(1, selectedCarType);


                rs = pst.executeQuery();
                table.setModel(DbUtils.resultSetToTableModel(rs));


            } catch (Exception e) {
                e.printStackTrace();
            }


        } else {
            setVisible(false);
            new Reception();
        }

    }

    public static void main(String args[]) {
        new Pickup();
    }
}



