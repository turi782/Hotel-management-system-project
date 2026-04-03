package hotel.managment.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Reception extends JFrame implements ActionListener{
    JButton newCustomer,newRoom,department,allemployee,customers,managerInfo, searchroom,update,roomstatus,checkout,logout,pickup;

    Reception(){
        setLayout(null);
        setBounds(350,100,850,570);

        newCustomer=new JButton("New Customer Form");
        newCustomer.setBounds(10,30,200,30);
        newCustomer.setBackground(Color.BLACK);
        newCustomer.setForeground(Color.WHITE);
        newCustomer.addActionListener(this);
        add(newCustomer);

        newRoom=new JButton("Romms");
        newRoom.setBounds(10,70,200,30);
        newRoom.setBackground(Color.BLACK);
        newRoom.setForeground(Color.WHITE);
        newRoom.addActionListener(this);
        add(newRoom);

        department=new JButton("Department");
        department.setBounds(10,110,200,30);
        department.setBackground(Color.BLACK);
        department.setForeground(Color.WHITE);
        department.addActionListener(this);
        add(department);

        allemployee=new JButton("All Employee");
        allemployee.setBounds(10,150,200,30);
        allemployee.setBackground(Color.BLACK);
        allemployee.setForeground(Color.WHITE);
        allemployee.addActionListener(this);
        add(allemployee);

        customers=new JButton("Customer Info");
        customers.setBounds(10,190,200,30);
        customers.setBackground(Color.BLACK);
        customers.setForeground(Color.WHITE);
        customers.addActionListener(this);
        add(customers);

        managerInfo=new JButton("Manager Info");
        managerInfo.setBounds(10,230,200,30);
        managerInfo.setBackground(Color.BLACK);
        managerInfo.setForeground(Color.WHITE);
        managerInfo.addActionListener(this);
        add(managerInfo);

        checkout=new JButton("Chack Out");
        checkout.setBounds(10,270,200,30);
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.addActionListener(this);
        add(checkout);

        update=new JButton("Update Status");
        update.setBounds(10,310,200,30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        add(update);

        roomstatus=new JButton("Update Rooms Status");
        roomstatus.setBounds(10,350,200,30);
        roomstatus.setBackground(Color.BLACK);
        roomstatus.setForeground(Color.WHITE);
        roomstatus.addActionListener(this);
        add(roomstatus);

        pickup=new JButton("Pickup Service");
        pickup.setBounds(10,390,200,30);
        pickup.setBackground(Color.BLACK);
        pickup.setForeground(Color.WHITE);
        pickup.addActionListener(this);
        add(pickup);

        searchroom =new JButton("Search Rooms");
        searchroom.setBounds(10,430,200,30);
        searchroom.setBackground(Color.BLACK);
        searchroom.setForeground(Color.WHITE);
        searchroom.addActionListener(this);
        add(searchroom);

        logout=new JButton("Logout");
        logout.setBounds(10,470,200,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.addActionListener(this);
        add(logout);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
        JLabel image=new JLabel(i1);
        image.setBounds(250,30,500,470);
        add(image);


        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==newCustomer){
            setVisible(false);
            new AddCustomer();
        } else if (ae.getSource()==newRoom){
            setVisible(false);
            new Rooms();

        } else if (ae.getSource()==department){
            setVisible(false);
            new Department();

        } else if ((ae.getSource()==allemployee)){
            setVisible(false);
            new EmployeeInfo();

        } else if ((ae.getSource()==managerInfo)){
            setVisible(false);
            new ManagerInfo();

        } else if (ae.getSource()==customers) {
            setVisible(false);
            new CustomerInfo();
        }else if(ae.getSource()==searchroom){
            setVisible(false);
            new SearchRoom();
        } else if (ae.getSource()==update){
            setVisible(false);
            new UpdateCheck();
        } else if (ae.getSource()==roomstatus){
            setVisible(false);
            new UpdateRoom();
        }else if(ae.getSource()==checkout){
            setVisible(false);
            new Checkout();
        } else if(ae.getSource()==logout){
            setVisible(false);
            System.exit(0);
        } else if (ae.getSource()==pickup){
            setVisible(false);
            new Pickup();

        }

    }

    public static void main(String args[]){
        new Reception();
    }
}
