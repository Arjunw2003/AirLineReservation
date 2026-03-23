import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class OnlineTest extends JFrame implements ActionListener {
    JButton b1;
    JPanel newPanel;
    JLabel userLabel, passLabel;
    final JTextField textField1, textField2;

    OnlineTest() {

        userLabel = new JLabel();
        userLabel.setText("Username/Enrollment No");

        textField1 = new JTextField(15);

        passLabel = new JLabel();
        passLabel.setText("Password");
        textField2 = new JPasswordField(15);

        b1 = new JButton("LOGIN");

        newPanel = new JPanel(new GridLayout(3, 1));
        newPanel.add(userLabel);
        newPanel.add(textField1);
        newPanel.add(passLabel);
        newPanel.add(textField2);
        newPanel.add(b1);

        add(newPanel, BorderLayout.CENTER);

        b1.addActionListener(this);
        setTitle("LOGIN FORM");
    }

    public void actionPerformed(ActionEvent ae) {
        String user = textField1.getText();
        int userValue = Integer.parseInt(user);
        String passValue = textField2.getText();
        Boolean valid = true;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
        }
        try {
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "AK", "1508");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from studentInfo");
            while (rs.next()) {
                if (userValue == rs.getInt(1) && passValue.equals(rs.getString(2))) {
                    QuestionPaper paper = new QuestionPaper();
                    paper.setVisible(true);
                    valid = false;
                    dispose();
                    break;
                } else
                    valid = true;
            }
            if (valid) {
                System.out.println("Please enter valid username and password");
            }
        } catch (SQLException e) {
        }
    }

}

class LoginMain {
    public static void main(String arg[]) {

        OnlineTest form = new OnlineTest();
        form.setSize(300, 100);
        form.setVisible(true);

    }
}