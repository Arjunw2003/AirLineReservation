import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class AirMenu extends JFrame implements ActionListener{


    Container c=getContentPane();
    MenuBar mb = new MenuBar();
    ImageIcon i;
    JLabel l1;
    
    Menu m1 = new Menu("Flight's");
    MenuItem fly = new MenuItem("Flight_Details");
   
    


    Menu m2 = new Menu("Passenger");
    MenuItem pass = new MenuItem("Passenger_Details");

    Menu m3 = new Menu("Tickets");
    MenuItem book = new MenuItem("Book_Ticket");
   

    AirMenu() {
        setLayout(new FlowLayout(FlowLayout.RIGHT));
         
        mb.add(m1);
        mb.add(m2);
        mb.add(m3);
    

        m1.add(fly);
        fly.addActionListener(this);

        m2.add(pass);
        pass.addActionListener(this);

        m3.add(book);
        book.addActionListener(this);
      
        
        setMenuBar(mb);
        i=new ImageIcon("logo.jpg");
        l1=new JLabel("",i,JLabel.CENTER);
        c.add(l1);
	
        setSize(500, 500);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
    if(e.getSource()==fly){
        Flight fir=new Flight();
    }

if(e.getSource()==pass){
    passenger pas=new passenger();

}

if(e.getSource()==book){
    MyFrame frame=new MyFrame();
}

}

    public static void main(String args[]) {
        new AirMenu();
    }
}