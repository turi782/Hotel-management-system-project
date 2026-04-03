package hotel.managment.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchRoom extends JFrame implements ActionListener {
    JTable table;
    JButton back, subimt;
    JComboBox bedtype;
    JCheckBox available;

    SearchRoom() {

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("Search For Room");
        text.setFont(new Font("Tohama", Font.PLAIN, 20));
        text.setBounds(400, 30, 200, 30);
        add(text);

        JLabel lblbed = new JLabel("Bed Type");
        lblbed.setBounds(50, 100, 100, 20);
        add(lblbed);

        bedtype = new JComboBox(new String[]{"Single Bed", "Double Bed"});
        bedtype.setBounds(150, 100, 150, 25);
        bedtype.setBackground(Color.WHITE);
        add(bedtype);

        available = new JCheckBox("only display Available");
        available .setBounds(650, 100, 1580, 25);
        available.setBackground(Color.WHITE);
        add(available);


        JLabel lbl1 = new JLabel("Roomnumber");
        lbl1.setBounds(50, 160, 100, 20);
        add(lbl1);

        JLabel lbl2 = new JLabel("Available");
        lbl2.setBounds(270, 160, 100, 20);
        add(lbl2);

        JLabel lbl3 = new JLabel(" Cleaning Status");
        lbl3.setBounds(450, 160, 100, 20);
        add(lbl3);

        JLabel lbl4 = new JLabel("Prince");
        lbl4.setBounds(670, 160, 100, 20);
        add(lbl4);

        JLabel lbl5 = new JLabel("Bad Type");
        lbl5.setBounds(870, 160, 100, 20);
        add(lbl5);

        table = new JTable();
        table.setBounds(0, 200, 1000, 300);
        add(table);

        try {
            Conn c = new Conn();
            Connection conn = c.getConnection();

            String query = "SELECT * FROM room";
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

                String selectedBedType = (String) bedtype.getSelectedItem();

                PreparedStatement pst;
                ResultSet rs;


                if (available.isSelected()){

                    pst = conn.prepareStatement ("SELECT * FROM room WHERE availability = ? AND bed_type = ? ");
                    pst.setString(1, "Available");
                    pst.setString(2, selectedBedType);

                }else{

                    pst = conn.prepareStatement("SELECT * FROM room WHERE bed_type = ? ");

                    pst.setString(1, selectedBedType);

                }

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
        new SearchRoom();
    }
}



