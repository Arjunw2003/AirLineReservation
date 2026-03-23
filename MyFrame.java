
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.io.*;
class MyFrame extends JFrame implements ActionListener {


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
	 JLabel dob;
	 JComboBox date;
	 JComboBox month;
	 JComboBox year;
	 JLabel add;
	 JTextArea tadd;
	 JCheckBox term;
	 JButton sub;
	 JButton reset;

	 JLabel res;
	 

	 String dates[]
		= { "1", "2", "3", "4", "5",
			"6", "7", "8", "9", "10",
			"11", "12", "13", "14", "15",
			"16", "17", "18", "19", "20",
			"21", "22", "23", "24", "25",
			"26", "27", "28", "29", "30",
			"31" };
	 String months[]
		= { "Jan", "feb", "Mar", "Apr",
			"May", "Jun", "July", "Aug",
			"Sup", "Oct", "Nov", "Dec" };
	 String years[]
		= { "1995", "1996", "1997", "1998",
			"1999", "2000", "2001", "2002",
			"2003", "2004", "2005", "2006",
			"2007", "2008", "2009", "2010",
			"2011", "2012", "2013", "2014",
			"2015", "2016", "2017", "2018",
			"2019","2020","2021","2022" };

		
		
	
	public MyFrame()
	{
		setTitle("** AIRLINE RESERVATION SYSTEM**");
		setBounds(300, 90, 900, 600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(true);

		c = getContentPane();
		c.setLayout(null);

		title = new JLabel("**FLIGHT BOOKING**");
		title.setFont(new Font("Arial", Font.PLAIN, 30));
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
		mno.setLocation(100, 170);
		c.add(mno);

		tmno = new JTextField();
		tmno.setFont(new Font("Arial", Font.PLAIN, 10));
		tmno.setSize(190, 20);
		tmno.setLocation(200, 170);
		c.add(tmno);

		gender = new JLabel("Gender");
		gender.setFont(new Font("Arial", Font.PLAIN, 20));
		gender.setSize(100, 20);
		gender.setLocation(100, 200);
		c.add(gender);

		male = new JRadioButton("Male");
		male.setFont(new Font("Arial", Font.PLAIN, 15));
		male.setSelected(true);
		male.setSize(75, 20);
		male.setLocation(200, 200);
		c.add(male);

		female = new JRadioButton("Female");
		female.setFont(new Font("Arial", Font.PLAIN, 15));
		female.setSelected(false);
		female.setSize(80, 20);
		female.setLocation(275, 200);
		c.add(female);

		gengp = new ButtonGroup();
		gengp.add(male);
		gengp.add(female);

		dob = new JLabel("DOB");
		dob.setFont(new Font("Arial", Font.PLAIN, 20));
		dob.setSize(100, 20);
		dob.setLocation(100, 250);
		c.add(dob);

		date = new JComboBox(dates);
		date.setFont(new Font("Arial", Font.PLAIN, 15));
		date.setSize(50, 20);
		date.setLocation(200, 250);
		c.add(date);

		month = new JComboBox(months);
		month.setFont(new Font("Arial", Font.PLAIN, 15));
		month.setSize(60, 20);
		month.setLocation(250, 250);
		c.add(month);

		year = new JComboBox(years);
		year.setFont(new Font("Arial", Font.PLAIN, 15));
		year.setSize(60, 20);
		year.setLocation(320, 250);
		c.add(year);

		add = new JLabel("Address");
		add.setFont(new Font("Arial", Font.PLAIN, 20));
		add.setSize(100, 20);
		add.setLocation(100, 300);
		c.add(add);

		tadd = new JTextArea();
		tadd.setFont(new Font("Arial", Font.PLAIN, 15));
		tadd.setSize(200, 75);
		tadd.setLocation(200, 300);
		tadd.setLineWrap(true);
		c.add(tadd);

		term = new JCheckBox("Accept Terms And Conditions.");
		term.setFont(new Font("Arial", Font.PLAIN, 15));
		term.setSize(250, 20);
		term.setLocation(150, 400);
		c.add(term);

		sub = new JButton("Submit");
		sub.setFont(new Font("Arial", Font.PLAIN, 15));
		sub.setSize(100, 20);
		sub.setLocation(150, 450);
		sub.addActionListener(this);
		c.add(sub);

		reset = new JButton("Reset");
		reset.setFont(new Font("Arial", Font.PLAIN, 15));
		reset.setSize(100, 20);
		reset.setLocation(270, 450);
		reset.addActionListener(this);
		c.add(reset);

		res = new JLabel("");
		res.setFont(new Font("Arial", Font.PLAIN, 20));
		res.setSize(500, 25);
		res.setLocation(100, 500);
		c.add(res);

	
        c.setBackground(Color.orange);
		c.setForeground(Color.red);
		setVisible(true);
		
                    
	}

	
	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == sub) {
			if (term.isSelected()) {


    String Name=tname.getText();
    String Lastname=tsir.getText();
    String Mobile=tmno.getText();
    int mob=Integer.parseInt(Mobile);
    String Address=tadd.getText();
String time=  (String)date.getSelectedItem()+ "/" + (String)month.getSelectedItem()+ "/" + (String)year.getSelectedItem();
   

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
 String str = "INSERT INTO passengers values( '"+Name+"', '"+Lastname+"', '"+mob+"','"+Address+"', '"+time+"','"+gender+"')";
    Statement stmt =con.createStatement();
    stmt.executeUpdate(str);


    JOptionPane.showMessageDialog(null,"Customer Added");
}catch(Exception e2){}
}
}
else if (e.getSource() == reset) {
	String def = "";
	tname.setText(def);
	tadd.setText(def);
	tmno.setText(def);
	res.setText(def);
	term.setSelected(false);
	date.setSelectedIndex(0);
	month.setSelectedIndex(0);
	year.setSelectedIndex(0);
	}
}


	
	public static void main(String[] args) throws Exception
	{
		MyFrame f = new MyFrame();
	}
}




	

