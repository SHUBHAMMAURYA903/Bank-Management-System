package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Transactions extends JFrame implements ActionListener{
    JButton deposit,Withdrawl,statement,cash,pinchange,Balance,exit;
    String pinnumber;
 public Transactions(String pinnumber){
    this.pinnumber=pinnumber;
      setLayout(null);
    ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atmmachine.jpg"));
    Image i2 = i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
     ImageIcon i3= new ImageIcon(i2);
     JLabel image = new JLabel(i3);
     image.setBounds(0,0,900,900);
     add(image);

     JLabel text = new JLabel("please select your Transaction");
     text.setBounds(210,300,700,35);
     text.setForeground(Color.WHITE);
     text.setFont(new Font("System", Font.BOLD,16));
     image.add(text); 

      deposit =new JButton("Deposit");
     deposit.setBounds(170,450,150,30);
     deposit.addActionListener(this);
     image.add(deposit);

      Withdrawl =new JButton("Cash Withdrawl");
     Withdrawl.setBounds(355,450,150,30);
     Withdrawl.addActionListener(this);
     image.add(Withdrawl);

      cash =new JButton("Fast Cash");
     cash.setBounds(170,487,150,30);
     cash.addActionListener(this);
     image.add(cash);

     statement =new JButton("Mini Statement");
     statement.setBounds(355,487,150,30);
     statement.addActionListener(this);
     image.add(statement);

      pinchange =new JButton("Pin Change");
     pinchange.setBounds(170,525,150,30);
     pinchange.addActionListener(this);
     image.add(pinchange);

     Balance =new JButton("Balance Enquiry");
     Balance.setBounds(355,525,150,30);
     Balance.addActionListener(this);
     image.add(Balance);

     exit =new JButton("Exit");
     exit.setBounds(355,563,150,30);
     exit.addActionListener(this);
     image.add(exit); 

    setSize(900, 900);
    setLocation(300,0);
     setUndecorated(true);
    setVisible(true);
  }

  public void actionPerformed(ActionEvent ae){
   if(ae.getSource()==exit){
    System.exit(0);
   } else if(ae.getSource()==deposit){
    setVisible(false);
    new Deposit(pinnumber).setVisible(true);
   }else if(ae.getSource() == Withdrawl){  
        setVisible(false);
        new Withdrawl(pinnumber).setVisible(true);
  } else if(ae.getSource()==cash){
    setVisible(false);
    new Fastcash(pinnumber).setVisible(true);
  }else if(ae.getSource()==pinchange){
    setVisible(false);
    new Pinchange(pinnumber).setVisible(true);
  } else if(ae.getSource()==Balance){
    setVisible(false);
     new BalanceEnquiry(pinnumber).setVisible(true);
     }else if(ae.getSource()==statement){
    
     new MiniStatement(pinnumber).setVisible(true);
}
}

  public static void main(String[] args) {
      new Transactions("");
  }
  
}
