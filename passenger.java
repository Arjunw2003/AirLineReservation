import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class passenger  extends JFrame implements ActionListener
{
    Container c;
    JLabel title;
    JLabel name;
    JTextField tname;
    JLabel surname;
    JTextField tsir;
    JLabel mno;
    JTextField tmno;
    JLabel gender;
    JRadioButton male;
    JRadioButton female;
    ButtonGroup gengp; 
    JLabel add;
    JTextArea tadd;
    JCheckBox term;
    JButton sub;
    JButton reset;
    JLabel res;
    JLabel pass;
    JTextField tpass;
    JLabel nic;
    JTextField tnic;

  passenger(){
    setTitle("** AIRLINE RESERVATION SYSTEM**");
    setBounds(300, 90, 900, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setResizable(true);

    c = getContentPane();
    c.setLayout(null);

    title = new JLabel("**CUSTOMER DETAILS**");
    title.setFont(new Font("Arial", Font.PLAIN, 25));
    title.setSize(300, 30);
    title.setLocation(300, 30);
    c.add(title);

    name = new JLabel("Name");
    name.setFont(new Font("Arial", Font.PLAIN, 20));
    name.setSize(100, 20);
    name.setLocation(100, 100);
    c.add(name);

    tname = new JTextField();
    tname.setFont(new Font("Arial", Font.PLAIN, 15));
    tname.setSize(190, 20);
    tname.setLocation(200, 100);
    c.add(tname);

    surname = new JLabel("SirName");
    surname.setFont(new Font("Arial", Font.PLAIN, 20));
    surname.setSize(100, 20);
    surname.setLocation(100, 140);
    c.add(surname);

    tsir = new JTextField();
    tsir.setFont(new Font("Arial", Font.PLAIN, 15));
    tsir.setSize(190, 20);
    tsir.setLocation(200, 140);
    c.add(tsir);

    mno = new JLabel("Mobile");
    mno.setFont(new Font("Arial", Font.PLAIN, 20));
    mno.setSize(190, 20);
    mno.setLocation(100, 175);
    c.add(mno);

    tmno = new JTextField();
    tmno.setFont(new Font("Arial", Font.PLAIN, 15));
    tmno.setSize(190, 20);
    tmno.setLocation(200, 175);
    c.add(tmno);

    pass = new JLabel("PassportNo.");
    pass.setFont(new Font("Arial", Font.PLAIN, 20));
    pass.setSize(190, 20);
    pass.setLocation(90, 210);
    c.add(pass);

    tpass = new JTextField();
    tpass.setFont(new Font("Arial", Font.PLAIN, 15));
    tpass.setSize(190, 20);
    tpass.setLocation(200, 210);
    c.add(tpass);

    nic = new JLabel("NIC No.");
    nic.setFont(new Font("Arial", Font.PLAIN, 20));
    nic.setSize(190, 20);
    nic.setLocation(100, 250);
    c.add(nic);

    tnic = new JTextField();
    tnic.setFont(new Font("Arial", Font.PLAIN, 15));
    tnic.setSize(190, 20);
    tnic.setLocation(200, 250);
    c.add(tnic);

    gender = new JLabel("Gender");
    gender.setFont(new Font("Arial", Font.PLAIN, 20));
    gender.setSize(100, 20);
    gender.setLocation(100, 300);
    c.add(gender);

    male = new JRadioButton("Male");
    male.setFont(new Font("Arial", Font.PLAIN, 15));
    male.setSelected(true);
    male.setSize(75, 20);
    male.setLocation(200, 300);
    c.add(male);

    female = new JRadioButton("Female");
    female.setFont(new Font("Arial", Font.PLAIN, 15));
    female.setSelected(false);
    female.setSize(80, 20);
    female.setLocation(280, 300);
    c.add(female);

    gengp = new ButtonGroup();
    gengp.add(male);
    gengp.add(female);

    add = new JLabel("Address");
    add.setFont(new Font("Arial", Font.PLAIN, 20));
    add.setSize(100, 20);
    add.setLocation(100, 350);
    c.add(add);

    tadd = new JTextArea();
    tadd.setFont(new Font("Arial", Font.PLAIN, 15));
    tadd.setSize(200, 75);
    tadd.setLocation(200, 350);
    tadd.setLineWrap(true);
    c.add(tadd);

    term = new JCheckBox("Accept Terms And Conditions.");
    term.setFont(new Font("Arial", Font.PLAIN, 15));
    term.setSize(250, 20);
    term.setLocation(150, 450);
    c.add(term);

    sub = new JButton("Add");
    sub.setFont(new Font("Arial", Font.PLAIN, 15));
    sub.setSize(100, 20);
    sub.setLocation(150, 500);
    sub.addActionListener(this);
    c.add(sub);

    reset = new JButton("Cancel");
    reset.setFont(new Font("Arial", Font.PLAIN, 15));
    reset.setSize(100, 20);
    reset.setLocation(290, 500);
    reset.addActionListener(this);
    c.add(reset);

 

    res = new JLabel("");
    res.setFont(new Font("Arial", Font.PLAIN, 20));
    res.setSize(500, 25);
    res.setLocation(120, 600);
    c.add(res);


    c.setBackground(Color.orange);
    c.setForeground(Color.red);
    setVisible(true);
    
                
}
public void actionPerformed(ActionEvent e)
{


    String Name=tname.getText();
    String Lastname=tsir.getText();
    String Mobile=tmno.getText();
    int mob=Integer.parseInt(Mobile);
    String Address=tadd.getText();
    String Passport=tpass.getText();
    String Nic=tnic.getText();
    int nic = Integer.parseInt(Nic);

     String gender=null;


     if (male.isSelected()){

     
                gender = "Male";
     }
            else{
                gender = "Female";
            }
                
try{
    
    Class.forName("oracle.jdbc.driver.OracleDriver");

}
catch(ClassNotFoundException e1){
    System.out.println(e1);
}
try{
    Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","RJ","9322");
    String str = "INSERT INTO customerDetails values( '"+Name+"', '"+Lastname+"', '"+mob+"','"+Address+"', '"+Passport+"', '"+nic+"','"+gender+"')";
    Statement stmt =con.createStatement();
    stmt.executeUpdate(str);


    JOptionPane.showMessageDialog(null,"Customer Added");
}catch(Exception e2){}
}


public static void main ( String s[]){
   passenger pas= new passenger();
}
  }  
