package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
;
public class BalanceEnquiry  extends JFrame implements ActionListener{
   JButton change,back;
   String pinnumber;
BalanceEnquiry(String pinnumber){
  this.pinnumber =pinnumber;
  
    setLayout(null);
    ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("atmmachine.jpg"));
    Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel image =new JLabel(i3);
    image.setBounds(0,0,900,900);
    add(image); 

     back = new JButton("BACK");
    back.setBounds(360,562,150,30);
    back.addActionListener(this);
    image.add(back);
      

    setSize(900,900);
    setLocation(300,0);
    setUndecorated(true);
    setVisible(true);
       int balance =0;
    Conn c=new Conn();
    try{
          ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
         
          while(rs.next()){
            if(rs.getString("type").equals("Deposit")){
            balance += Integer.parseInt(rs.getString("amount"));
          } else {
            balance -=Integer.parseInt(rs.getString("amount"));
          
        }
      }
}  catch (Exception e){
  System.out.println(e);
}

JLabel text = new JLabel("Your Current Account Balance is Rs " +balance);
     text.setBounds(210,300,700,35);
     text.setForeground(Color.WHITE);
     image.add(text); 
    
    }

public void actionPerformed(ActionEvent ae){
  setVisible(false);
  new Transactions(pinnumber).setVisible(true);
}
  
    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
