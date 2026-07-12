package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
public class Login extends JFrame implements  ActionListener {
    JButton login,signup,clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("atm.png"));
        Image i2 = i1.getImage().getScaledInstance(65,65,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(90,10,100,100);
        add(label);

        JLabel text =new JLabel("Welcome to ATM");
        text.setFont(new Font("osward",Font.BOLD,38));
        text.setBounds(200,40,400,40);
         add(text);

          JLabel cardno =new JLabel("CARD NO:");
        cardno.setFont(new Font("Raleway",Font.BOLD,28));
       cardno.setBounds(120,150,150,40);
         add(cardno);
                cardTextField =new JTextField();
         cardTextField.setBounds(270,158,250,30);
         cardTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(cardTextField);

          JLabel pin =new JLabel("Enter PIN:");
       pin.setFont(new Font("Raleway",Font.BOLD,28));
        pin.setBounds(120,220,200,40);
         add(pin);

         pinTextField = new JPasswordField();
         pin.setFont(new Font("Raleway",Font.BOLD,28));
         pinTextField.setBounds(270,225,250,30);  
         add(pinTextField);

        login=new JButton("SIGN IN");
         login.setBounds(270,300, 100, 30);
         login.setBackground(Color.BLACK);
         login.setForeground(Color.white);
         login.addActionListener(this);
         add(login);


        clear = new JButton("CLEAR");
         clear.setBounds(420,300,100,30);
         clear.setBackground(Color.BLACK);
         clear.setForeground(Color.white);
         clear.addActionListener(this);
         add(clear);
         signup = new JButton("SIGNUP");
         signup.setBounds(250,350,280,30);
         signup.setBackground(Color.BLACK);
         signup.setForeground(Color.white);
         signup.addActionListener(this);
         add(signup);

         
        getContentPane().setBackground(Color.WHITE); 

        setSize(800,450);
        setLocation(550,350);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
            if(ae.getSource()==clear){
               cardTextField.setText("");
               pinTextField.setText("");
            } else if  (ae.getSource()== login){
                  Conn conn = new Conn();
                  String cardnumber = cardTextField.getText();
                  String pinnumber =pinTextField.getText();
                  String query="select * from login Where cardnumber ='"+cardnumber+"'and pin ='"+pinnumber+"'";
                  try {
                    ResultSet rs =  conn.s.executeQuery(query);
                    if(rs.next()){
                      setVisible(false);
                      new Transactions(pinnumber).setVisible(true);
                    }else{
                      JOptionPane.showMessageDialog(null, "Incorrect card NUmber or Pin");
                    }
                  } catch (Exception e) {
                    System.out.println(e);
                  }
            }else if   (ae.getSource()==signup){
              setVisible(false);
              new SignupOne().setVisible(true);
            }
    }
  public static void main(String[] args) {
        new Login();
    }
}