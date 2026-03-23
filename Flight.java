import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Flight extends JFrame {
Panel panel=new Panel();
    String[] col1 ={ "From", "To", "Price", "Time" };
     String[] col2 = { "From", "To", "Price", "Time" };


 String[][] row1 = { { "Aurangabad", "Bangalore", "3125", "16:30" }, { "Kannad", "Chennai ", "3225", "19:00" }, { "Aurangabad", "Delhi", "1425 ", "08:30" }, { "Aurangabad", "Goa", "1025 ", "09:50" }, { "Kannad", "Hyderabad", "1525", "11:00" }, { "Aurangabad", "Kolkata", "3825 ", "05:30" }, { "Aurangabad", "Lucknow", "3025 ", "05:30" }, { "Ambad", "Mumbai", "1725", "12:00" }, { "Aurangabad", "Vishakapatnam", "3725", "19:00" } };
String[][] row2 = { { "Aurangabad", "Bali", "21485", "06:20" }, { "Aurangabad", "Bangkok", "9000", "20:45" }, { "Aurangabad", "Cairo", "22975", "10:25" }, { "Aurangabad", "CapeTown", "42500", "16:45" }, { "Aurangabad", "Chicago", "35000", "06:30" }, { "Aurangabad", "Dubai", "12000", "08:15" }, { "Aurangabad", "Kannad", "18500", "06:50" }, { "Goa", "HongKong", "20845", "12:00" }, { "Aurangabad", "Kannad", "22000", "10:45" }, { "Aurangabad", "London", "22600", "14:35" }, { "Aurangabad", "Kannad", "35000", "22:00" }, { "Chennai", "Melbourne", "27800", "21:15" }, { "Aurangabad", "New York", "32000", "08:50" }, { "Aurangabad", "Paris", "18500", "18:45" }, { "Aurangabad", "Pune", "19900", "20:00"}, { "Aurangabad", "SanFrancisco", "35000", "12:00"}, { "Aurangabad", "shanghai", "24430", "10:15" }, { "Trivandrum", "Singapore", "9000", "21:10" }, { "Aurangabad", "Sydney", "27800", "12:00"}, { "Aurangabad", "Toronto", "35000", "17:00 " } };
    Flight(){


        setTitle("**Flight_Details**");
		setBounds(300, 90, 900, 600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        
		setResizable(true);

		
        
        JTable Flight1 = new JTable(row1, col1);
		JTable Flight2 = new JTable(row2, col2);
        
		JScrollPane JSP1 = new JScrollPane(Flight1, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		JScrollPane JSP2 = new JScrollPane(Flight2, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	
		
		panel.add(JSP1);
		panel.add(JSP2);
       
        panel.setBackground(Color.orange);
		
         add(panel);
         
		setVisible(true);
    }
    public static void main(String s[])
    {
        new Flight();
    }
}