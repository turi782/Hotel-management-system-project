package hotel.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

public class
AddCustomer extends JFrame implements ActionListener {
    JComboBox comboid;
    JLabel  lblchekintime;
    JTextField tfname,tfnumber,tfcountry,tfdeposite;
    JRadioButton rdmale, rdfemale;
    Choice croom;
    JButton add, back;

    AddCustomer() {
        setLayout(null);
        setBounds(350, 100, 800, 550);

        JLabel lbltext = new JLabel("New Customer Form");
        lbltext.setBounds(100, 20, 300, 30);
        lbltext.setFont(new Font("Raleway", Font.BOLD, 20));
        add(lbltext);

        JLabel lblid = new JLabel("ID");
        lblid.setBounds(35, 80, 100, 20);
        add(lblid);

        String option[] = {"Cnic Card", "Passport", "Driver License", "voter_id Card", "Ration Card"};
        comboid = new JComboBox(option);
        comboid.setBounds(200, 80, 150, 25);
        comboid.setBackground(Color.WHITE);
        add(comboid);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(35, 120, 100, 20);
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(200, 120, 150, 25);
        add(tfname);

        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(35, 160, 100, 20);
        add(lblnumber);

        tfnumber = new JTextField();
        tfnumber.setBounds(200, 160, 150, 25);
        add(tfnumber);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(35, 200, 100, 20);
        add(lblgender);

        rdmale = new JRadioButton("Male");
        rdmale.setBounds(200, 200, 70, 25);
        add(rdmale);

        rdfemale = new JRadioButton("Female");
        rdfemale.setBounds(280, 200, 80, 25);
        add(rdfemale);


        JLabel lblcountry = new JLabel("Country");
        lblcountry.setBounds(35, 240, 100, 20);
        add(lblcountry);

        tfcountry = new JTextField();
        tfcountry.setBounds(200, 240, 150, 25);
        add(tfcountry);


        JLabel lblroom = new JLabel("Rooms Number");
        lblroom.setBounds(35, 280, 160, 20);
        add(lblroom);

        croom = new Choice();

        try {

            Conn c = new Conn();
            Connection conn = c.getConnection();

            String query = "SELECT * FROM room WHERE availability = 'Available'";
            PreparedStatement pst = conn.prepareStatement(query);

            try (ResultSet rs = pst.executeQuery(query)) {

                while (rs.next()) {
                    croom.add(rs.getString("roomnumber"));
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        croom.setBounds(200, 280, 150, 25);
        croom.setBackground(Color.WHITE);
        add(croom);

        JLabel lbltime = new JLabel("Checkin time");
        lbltime.setBounds(35, 320, 160, 20);
        add(lbltime);

        Date date = new Date();
        lblchekintime = new JLabel(" " + date);
        lblchekintime.setBounds(200, 320, 200, 25);
        add(lblchekintime);

        JLabel lbldeposite = new JLabel("Deposit");
        lbldeposite.setBounds(35, 360, 100, 20);
        add(lbldeposite);

        tfdeposite = new JTextField();
        tfdeposite.setBounds(200, 360, 160, 25);
        add(tfdeposite);

        add = new JButton("Add");
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setBounds(50, 410, 120, 25);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(200, 410, 120, 25);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fifth.png"));
        Image i2 = i1.getImage().getScaledInstance(300, 400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 50, 300, 400);
        add(image);


        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String id=(String) comboid.getSelectedItem();
            String name=tfname.getText();
            String number=tfnumber.getText();
            String gender=null;
            if(rdmale.isSelected()){
                gender = "Male";
            }else{
                gender = "Female";
            }
            String country=tfcountry.getText();
            String room=croom.getSelectedItem();
            String checktime=lblchekintime.getText();
            String deposit= tfdeposite.getText();

            try {
                Conn c = new Conn();
                Connection conn = c.getConnection();

                String query = "INSERT INTO customer(documents,name,number,gender,country,room,checktime,deposit) VALUES (?,?,?,?,?,?,?,?)";
                String query2 = "UPDATE room SET availability  = 'Occupied' WHERE roomnumber = '"+room+"'";
                PreparedStatement pst= conn.prepareStatement(query);
                PreparedStatement pst1= conn.prepareStatement(query2);
                pst.setString(1,id);
                pst.setString(2,name);
                pst.setString(3,number);
                pst.setString(4,gender);
                pst.setString(5,country);
                pst.setString(6,room);
                pst.setString(7,checktime);
                pst.setString(8,deposit);

                pst.executeUpdate();
                pst1.executeUpdate();

                JOptionPane.showMessageDialog(null, "Employee Added Successfully");

                setVisible(false);
                new Reception();

            }catch (Exception e){
                e.printStackTrace();
            }

        }
        if (ae.getSource() == back) {
            new Reception();
            setVisible(false);

        }
    }
        public static void main(String Args[]){
            new AddCustomer();
        }
    }
