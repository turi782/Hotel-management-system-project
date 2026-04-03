package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AddEmployee extends JFrame implements ActionListener{

    JTextField tfname,tfage,tfsalary,tfphone,tfemail,tfcnic;
    JRadioButton rdmale,rdfemale;
    JButton submit;
    JComboBox cbjob;
    AddEmployee(){
        setLayout(null);

        JLabel lblname= new JLabel("Name");
        lblname.setBounds(60 ,30,120,30);
        lblname.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblname);

         tfname=new JTextField();
        tfname.setBounds(200,30,210,30);
        add(tfname);

        JLabel lblage= new JLabel("Age");
        lblage.setBounds(60 ,80,120,30);
        lblage.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblage);

        tfage=new JTextField();
        tfage.setBounds(200,80,210,30);
        add(tfage);

        JLabel lblgender= new JLabel("Gender");
        lblgender.setBounds(60 ,130,120,30);
        lblgender.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblgender);

        rdmale= new JRadioButton("Male");
        rdmale.setBounds(200,130,70,30);
        rdmale.setFont(new Font("Tohamo",Font.PLAIN,14));
        rdmale.setBackground(Color.WHITE);
        add(rdmale);

        rdfemale= new JRadioButton("Female");
        rdfemale.setBounds(280,130,80,30);
        rdfemale.setFont(new Font("Tohamo",Font.PLAIN,14));
        rdfemale.setBackground(Color.WHITE);
        add(rdfemale);

        ButtonGroup bg=new ButtonGroup();
        bg.add(rdmale);
        bg.add(rdfemale);

        JLabel lbljob= new JLabel("Job");
        lbljob.setBounds(60 ,180,120,30);
        lbljob.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lbljob);

       String str[]={"Front Disk Clerke","protector","Housekeeping","Kitchan staff","Room Service","Manager"};
       cbjob= new JComboBox(str);
       cbjob.setBounds(200,180,150,30);
       cbjob.setBackground(Color.WHITE);
       add(cbjob);

        JLabel lblsalary= new JLabel("Salary");
        lblsalary.setBounds(60 ,230,120,30);
        lblsalary.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblsalary);

        tfsalary=new JTextField();
        tfsalary.setBounds(200,230,150,30);
        add(tfsalary);

        JLabel lblphone= new JLabel("phone");
        lblphone.setBounds(60 ,280,120,30);
        lblphone.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblphone);

        tfphone=new JTextField();
        tfphone.setBounds(200,280,150,30);
        add(tfphone);

        JLabel lblemail= new JLabel("Email");
        lblemail.setBounds(60 ,330,120,30);
        lblemail.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblemail);

        tfemail=new JTextField();
        tfemail.setBounds(200,330,150,30);
        add(tfemail);

        JLabel lblaadhar= new JLabel("CNIC");
        lblaadhar.setBounds(60 ,380,120,30);
        lblaadhar.setFont(new Font("Tahoma",Font.PLAIN,17));
        add(lblaadhar);

        tfcnic=new JTextField();
        tfcnic.setBounds(200,380,150,30);
        add(tfcnic);


        submit=new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setBounds(200,430,150,30);
        add(submit);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/tenth.jpg"));
        Image i2= i1.getImage().getScaledInstance(450,450,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(380,60,450,370);
        add(image);


        getContentPane().setBackground(Color.WHITE);
        setBounds(200,100,850,540);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){
        String name = tfname.getText();
        String age = tfage.getText();
        String phone = tfphone.getText();
        String salary =tfsalary.getText();
        String email = tfemail.getText();
        String cnic = tfcnic.getText();

        String gender=null;
        if(rdmale.isSelected()){
            gender="Male";

        }else if(rdfemale.isSelected()){
            gender="Female";
        }

        String job = (String) cbjob.getSelectedItem();

        try{
            Conn c = new Conn();
            Connection conn = c.getConnection();


            String query = "INSERT INTO employee (name, age, gender, job, salary, phone, email, cnic)  VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(query);
             pst.setString(1, name);
             pst.setString(2, age);
             pst.setString(3, gender);
             pst.setString(4, job);
             pst.setString(5, salary);
             pst.setString(6, phone);
             pst.setString(7, email);
             pst.setString(8, cnic);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Employee Added Successfully");

            setVisible(false);


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public static void main(String Args[]){
        new AddEmployee();
    }
}
