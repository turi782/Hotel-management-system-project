package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddDriver extends JFrame implements ActionListener{

    JTextField  tfname, tfage, tfcompany,tfmodel,tflocation;
    JComboBox avialablecombo, gendercombo;
    JButton add,cancel;
    AddDriver() {

            JLabel heading = new JLabel("Add Driver");
            heading.setFont(new Font("Tohama", Font.BOLD, 18));
            heading.setBounds(150, 10, 200, 20);
            add(heading);

            JLabel lblname = new JLabel("Name");
            lblname.setFont(new Font("Tohama", Font.PLAIN, 18));
            lblname.setBounds(60, 70, 150, 30);
            add(lblname);

            tfname = new JTextField();
            tfname.setBounds(200, 70, 150, 30);
            add(tfname);

            JLabel lblavialableage = new JLabel("Age");
            lblavialableage.setFont(new Font("Tohama", Font.PLAIN, 18));
            lblavialableage.setBounds(60, 110, 150, 30);
            add(lblavialableage);

           tfage = new JTextField();
           tfage.setBounds(200, 110, 150, 30);
           add(tfage);


            JLabel lblclean = new JLabel("Gender");
            lblclean.setFont(new Font("Tohama", Font.PLAIN, 18));
            lblclean.setBounds(60, 160, 150, 30);
            add(lblclean);

            String cleanOption[] = {"Male", "Female"};
            gendercombo = new JComboBox(cleanOption);
            gendercombo.setBounds(200, 160, 150, 30);
            gendercombo.setBackground(Color.WHITE);
            add(gendercombo);

            JLabel lblprice = new JLabel("Car acompany");
            lblprice.setFont(new Font("Tohama", Font.PLAIN, 18));
            lblprice.setBounds(60, 200, 120, 30);
            add(lblprice);

            tfcompany = new JTextField();
            tfcompany.setBounds(200, 200, 150, 30);
            add( tfcompany);

        JLabel lbltype = new JLabel("Car Model");
        lbltype.setFont(new Font("Tohama", Font.PLAIN, 18));
        lbltype.setBounds(60, 240, 150, 30);
        add(lbltype);

        tfmodel = new JTextField();
        tfmodel.setBounds(200, 240, 150, 30);
        add(tfmodel);

        JLabel lblavialabile = new JLabel("Availability");
        lblavialabile .setFont(new Font("Tohama", Font.PLAIN, 18));
        lblavialabile .setBounds(60, 280, 150, 30);
        add(lblavialabile );


        String avialableOption[] = {"Available","Busy"};
        avialablecombo = new JComboBox(avialableOption);
        avialablecombo.setBounds(200, 280, 150, 30);
        avialablecombo.setBackground(Color.WHITE);
        add(avialablecombo);


        JLabel lbllocation = new JLabel("Location");
        lbllocation.setFont(new Font("Tohama", Font.PLAIN, 18));
        lbllocation.setBounds(60, 320, 150, 30);
        add(lbllocation);

        tflocation = new JTextField();
        tflocation.setBounds(200, 320, 150, 30);
        add(tflocation);



            add = new JButton("Add Driver");
            add.setForeground(Color.WHITE);
            add.setBackground(Color.BLACK);
            add.setBounds(60, 370, 130, 30);
            add.addActionListener(this);
            add(add);

            cancel = new JButton("Cancel");
            cancel.setForeground(Color.WHITE);
            cancel.setBackground(Color.BLACK);
            cancel.setBounds(220, 370, 130, 30);
            cancel.addActionListener(this);
            add(cancel);

            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/eleven.jpg"));
            Image i2 =i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
            ImageIcon i3=new ImageIcon(i2);
            JLabel image=new JLabel(i3);
            image.setBounds(400, 30, 500, 300);
            add(image);

            setLayout(null);
            getContentPane().setBackground(Color.WHITE);
            setBounds(300, 100, 850, 470);
            setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==add){
            String name = tfname.getText();
            String age =tfage.getText();
            String gender = (String)gendercombo.getSelectedItem();
            String company = tfcompany.getText();
            String available = (String)avialablecombo.getSelectedItem();
            String location = tflocation.getText();

            try{

                Conn c = new Conn();
                Connection conn = c.getConnection();

                String query = "INSERT INTO driver(name, age, gender,compnay,status,location) VALUES (?,?,?,?,?,?)";
                PreparedStatement pst= conn.prepareStatement(query);

                pst.setString(1,name);
                pst.setString(2,age);
                pst.setString(3,gender);
                pst.setString(4,company);
                pst.setString(5,available);
                pst.setString(6,location);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "Driver Added Successfully");

                setVisible(false);



            } catch (Exception e) {
                e.printStackTrace();
            }

        }else if(ae.getSource()==cancel){
            setVisible(false);
        }


    }

    public static void main(String Args[]) {
        new AddDriver();
    }
}

