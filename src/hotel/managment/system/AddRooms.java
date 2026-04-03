package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddRooms extends JFrame implements ActionListener{

    JTextField tfroom,tfprice;
    JComboBox avialablecombo,cleanecombo,typecombo;
    JButton add,cancel;


    AddRooms(){

        JLabel heading=new JLabel("Add Rooms");
        heading.setFont(new Font("Tohama",Font.BOLD,18));
        heading.setBounds(150,20,200,20);
        add(heading);

        JLabel lblroom=new JLabel("Room Number");
        lblroom.setFont(new Font("Tohama",Font.PLAIN,18));
        lblroom.setBounds(60,80,150,30);
        add(lblroom);

        tfroom= new JTextField();
        tfroom.setBounds(200,80,150,30);
        add(tfroom);

        JLabel lblavialable=new JLabel("Available");
        lblavialable.setFont(new Font("Tohama",Font.PLAIN,18));
        lblavialable.setBounds(60,130,150,30);
        add(lblavialable);

        String avialableOption[]={"Available","Occupied"};
        avialablecombo=new JComboBox(avialableOption);
        avialablecombo.setBounds(200,130,150,30);
        avialablecombo.setBackground(Color.WHITE);
        add(avialablecombo);

        JLabel lblclean=new JLabel("Cleaning Status");
        lblclean.setFont(new Font("Tohama",Font.PLAIN,18));
        lblclean.setBounds(60,180,150,30);
        add(lblclean);

        String cleanOption[]={"Clean","Dirty"};
        cleanecombo=new JComboBox(cleanOption);
        cleanecombo.setBounds(200,180,150,30);
        cleanecombo.setBackground(Color.WHITE);
        add(cleanecombo);

        JLabel lblprice=new JLabel("Price");
        lblprice.setFont(new Font("Tohama",Font.PLAIN,18));
        lblprice.setBounds(60,230,120,30);
        add(lblprice);

        tfprice= new JTextField();
        tfprice.setBounds(200,230,150,30);
        add(tfprice);

        JLabel lbltype=new JLabel("Bed Type");
        lbltype.setFont(new Font("Tohama",Font.PLAIN,18));
        lbltype.setBounds(60,280,150,30);
        add(lbltype);

        String typeOption[]={"Single","Double"};
        typecombo=new JComboBox(typeOption);
        typecombo.setBounds(200,280,150,30);
        typecombo.setBackground(Color.WHITE);
        add(typecombo);

        add= new JButton("Add");
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.setBounds(60,350,130,30);
        add.addActionListener(this);
        add(add);

        cancel= new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(220,350,130,30);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/twelve.jpg"));
        JLabel image=new JLabel(i1);
        image.setBounds(400,30,420,300);
        add(image);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setBounds(200,100,850,540);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==add){
            String room= tfroom.getText();
            String avialability= (String)avialablecombo.getSelectedItem();
            String status= (String)cleanecombo.getSelectedItem();
            String price= tfprice.getText();
            String type= (String)typecombo.getSelectedItem();

            try{

                Conn c = new Conn();
                Connection conn = c.getConnection();

                String query = "INSERT INTO room(roomnumber, availability, cleaning_status, price, bed_type) VALUES (?,?,?,?,?)";
                PreparedStatement pst= conn.prepareStatement(query);

                pst.setString(1,room);
                pst.setString(2,avialability);
                pst.setString(3,status);
                pst.setString(4,price);
                pst.setString(5,type);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "Room Added Successfully");

                setVisible(false);



            } catch (Exception e) {
                e.printStackTrace();
            }

        }else if(ae.getSource()==cancel){
            setVisible(false);
        }

    }
    public static void main(String[]args){
        new AddRooms();

    }
}
