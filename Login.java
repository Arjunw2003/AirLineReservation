import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener
{
	Container c;
	JButton b1,b2;
	JTextField t1;
	JLabel title1,title2, l1,l2;
	JPasswordField t2;
	ImageIcon i;
	 JLabel l3;

	public Login()
{
    
setTitle( "AIRLINE RESERVATION SYSTEM");
setBounds(300, 90, 900, 600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	

		c = getContentPane();
		c.setLayout(null);
		
		title1 = new JLabel("AIRLINE RESERVATION ");
		title2 = new JLabel("SYSTEM");
	
		title1.setFont(new Font("Arial", Font.PLAIN, 25));
		title1.setSize(300, 30);
		title1.setLocation(300, 30);
		title2.setFont(new Font("Arial", Font.PLAIN, 25));
		title2.setSize(300, 30);
		title2.setLocation(380, 70);
		c.add(title1);
		c.add(title2);
	
 l1=new JLabel("Username");
c.add(l1);
l1.setBounds(300,100,90,40);
 l2=new JLabel("Password");

 c.add(l2);
l2.setBounds(300,180,90,40);
 t1= new JTextField();

 c.add(t1);
t1.setBounds(400,100,200,40);
 t2= new JPasswordField();

 c.add(t2);
t2.setBounds(400,180,200,40);
 b1= new JButton ("Login");
 c.add(b1);
b1.setBounds(300,240,80,50);
JButton b2= new JButton ("Cancel");
c.add(b2);
b2.setBounds(400,240,80,50);
b1.addActionListener(this);

i=new ImageIcon("logo.jpg");
        l3=new JLabel("AIRLINE",i,JLabel.CENTER);
        c.add(l1);

	
setSize(500,500);
setResizable(true);
setVisible(true);
c.setBackground(Color.ORANGE);
c.setBackground(Color.ORANGE);


	
}
public void actionPerformed(ActionEvent ae){
	Boolean valid=true;
	String uservalue=t1.getText();
	String passvalue=t2.getText();
	String User_arr[]={"kunal","kiran","arjun"};
	String Pass_arr[]={"2011620073","2011620102","2111620405"};
	for(int i=0;i<User_arr.length;i++){
			if(uservalue.equals(User_arr[i])&& passvalue.equals(Pass_arr[i]))
			{
					AirMenu frame=new AirMenu();
					frame.setVisible(true);
					valid=false;
					break;
			}
			else{
					valid=true;
			}
			if(valid){
					System.out.println("PLEASE ENTER VALID USERNAME AND PASSWORD");
			}

}
}

public static void main( String s[]){
	new Login();
}


}  
