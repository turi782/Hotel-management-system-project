package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame implements ActionListener{

    Choice ccustomer;
    TextField tfroom,tfname,tfchecktime,tfpaid,tfpaiding;
    JButton check,update,back;

    UpdateCheck(){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text =new JLabel("Update Status");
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
        lblroom.setBounds(30,120,100,20);
        add(lblroom);

        tfroom = new TextField();
        tfroom.setBounds(200,120,150,25);
        add(tfroom);

       JLabel lblname=new JLabel("Name");
       lblname.setBounds(30,160,100,20);
       add(lblname);

        tfname = new TextField();
        tfname.setBounds(200,160,150,25);
        add(tfname);

        JLabel lblchecktime=new JLabel("Checkin Time");
        lblchecktime.setBounds(30,200,100,20);
        add(lblchecktime);

        tfchecktime = new TextField();
        tfchecktime.setBounds(200,200,150,25);
        add(tfchecktime);

        JLabel lblpaid=new JLabel("Amount Paid");
        lblpaid.setBounds(30,240,100,20);
        add(lblpaid);

        tfpaid = new TextField();
        tfpaid.setBounds(200,240,150,25);
        add(tfpaid);

        JLabel lblpending= new JLabel("Pending Amount");
        lblpending.setBounds(30,280,100,20);
        add(lblpending);

        tfpaiding = new TextField();
        tfpaiding.setBounds(200,280,150,25);
        add(tfpaiding);

        check = new JButton("Chack");
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        check.setBounds(30,340,100,30);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(150,340,100,30);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(270,340,100,30);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/nine.jpg"));
        JLabel image =new JLabel(i1);
        image.setBounds(400,50,500,300);
        add(image);


        setBounds(200,100,950,500);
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
                    tfname.setText(rs.getString("name"));
                    tfchecktime.setText(rs.getString("checktime"));
                    tfpaid.setText(rs.getString("deposit"));
                }
                String query1 = "SELECT * FROM room WHERE roomnumber = '"+tfroom.getText()+"'";
                PreparedStatement pst1 = conn.prepareStatement(query1);
                ResultSet rs1 = pst1.executeQuery(query1);
                while (rs1.next()){
                    String price = rs1.getString("price");
                    int amountpaid = Integer.parseInt(price) - Integer.parseInt(tfpaid.getText());
                    tfpaiding.setText(""+ amountpaid);
                }

            }catch (Exception e){
                e.printStackTrace();
            }

        } else if (ae.getSource()==update){
            String number = ccustomer.getSelectedItem();
            String room = tfroom.getText();
            String name = tfname.getName();
            String checkin = tfchecktime.getName();
            String deposit = tfpaid.getName();

            try{
                Conn c = new Conn();
                Connection conn = c.getConnection();

                String query2 = ("UPDATE customer SET room = '"+room+"', name = '"+name+"' , checktime = '"+checkin+"',deposit = '"+deposit+"'");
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
        new UpdateCheck();
    }
}
