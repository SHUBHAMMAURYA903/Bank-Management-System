package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;
import javax.swing.*;


public class Withdrawl   extends JFrame implements ActionListener {
    JTextField amount;
    JButton Withdrawbutton,back;
    String pinnumber;
  public Withdrawl(String pinnumber){
    this.pinnumber =pinnumber;
     setLayout(null);
    ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atmmachine.jpg"));
      Image i2 = i1.getImage().getScaledInstance(900,900 ,Image.SCALE_DEFAULT);
      ImageIcon i3 =new ImageIcon(i2);
      JLabel image = new JLabel(i3);
      image.setBounds(0,0,900,900);
      add(image);

      image.setLayout(null);

      JLabel text =  new JLabel("Enter the amount you want to withdraw");  
      text.setForeground(Color.WHITE);
    text.setFont(new Font("System",Font.BOLD, 16));
    text.setBounds(170,300,400,20);
    image.add(text);
        amount= new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(170, 350, 320, 20);
        image.add(amount);

      Withdrawbutton = new JButton("Withdraw");
     Withdrawbutton.setBounds(355,525,150,30);
     Withdrawbutton.addActionListener(this);
     image.add(Withdrawbutton);

      back = new JButton("Back");
     back.setBounds(355,563,150,30);
     back.addActionListener(this);
     image.add(back);
        

  setSize(900,900);
  setLocation(300,0);
  setVisible(true);
  }
   public void actionPerformed(ActionEvent ae){

    if(ae.getSource()==Withdrawbutton){

        String number = amount.getText();
        Date date = new Date();

        
        if(number.equals("")){
            JOptionPane.showMessageDialog(null,"Please enter amount you want to withdraw");
            return;
        }

        
        long amountValue;

        try {
            amountValue = Long.parseLong(number);

            if(amountValue <= 0){
                JOptionPane.showMessageDialog(null,"Enter valid amount greater than 0");
                return;
            }

        } catch(Exception e){
            JOptionPane.showMessageDialog(null,"Only numeric values allowed");
            return;
        }

      
        try {
            Conn conn = new Conn();
             int balance = 0;

    ResultSet rs = conn.s.executeQuery("select * from bank where pin='" + pinnumber + "'");

    while(rs.next()){

        if(rs.getString("type").equals("Deposit")){
            balance += Integer.parseInt(rs.getString("amount"));
        }else{
            balance -= Integer.parseInt(rs.getString("amount"));
        }
    }

             if(balance < amountValue){
        JOptionPane.showMessageDialog(null, "Insufficient Balance");
        return;
    }

            String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdrawal','"+number+"')";

            conn.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null,"Rs " + number + " Withdrawn Successfully");

            setVisible(false);
            new Transactions(pinnumber).setVisible(true);

        } catch(Exception e){
            System.out.println(e);
        }

    }

    else if(ae.getSource()==back){
        setVisible(false);
        new Transactions(pinnumber).setVisible(true);
    }
}


  public static void main(String[] args) {
      new Withdrawl("");
  }
}
