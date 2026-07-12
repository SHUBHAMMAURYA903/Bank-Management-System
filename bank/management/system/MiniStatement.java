package bank.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class MiniStatement extends JFrame {
    MiniStatement(String pinnumber){
      setTitle("Mini Statement");

      setLayout(null);

      JLabel mini = new JLabel();
      mini.setBounds(20, 140, 350, 350);
        add(mini);

        JLabel bank = new JLabel("Indian Bank ");
         bank.setBounds(150, 20, 150, 20);
         add(bank);
       
         JLabel card= new JLabel();
         card.setBounds(20, 80, 300, 20);
         add(card);
       
        JLabel balance= new JLabel();
         balance.setBounds(20, 400, 300, 20);
         add(balance);

         
          try {
              
                Conn c = new Conn();
               ResultSet rs = c.s.executeQuery("select * from login where pin = '"+pinnumber+"'");
                 while(rs.next()){
                  card.setText("Card Number: "+ rs.getString("cardnumber").substring(0,4)+"XXXXXXXX"+ rs.getString("cardnumber").substring(12));
             
                 }
              
          } catch (Exception e) {
            System.out.println(e);
          }  
          try {
              Conn c1 = new Conn();
              
               ResultSet rs1 = c1.s.executeQuery("select * from login where pin = '"+pinnumber+"'");
                while(rs1.next()){
                  card.setText("Card Number:"+ rs1.getString("cardnumber").substring(0,4)+"XXXXXXXX"+rs1.getString("cardnumber").substring(12));
                  
                }
          } catch (Exception e) {
            System.out.println(e);
          }
          try{
              Conn c = new Conn();
              int bal=0;
                   ResultSet rs = c.s.executeQuery("select * from bank where pin='"+pinnumber+"'");
                    String text = "<html>";
                while(rs.next()){
                  mini.setText(mini.getText()+   "<html>" + rs.getString("Date")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br>");
                   if(rs.getString("type").equals("Deposit")){
                     bal+= Integer.parseInt(rs.getString("amount"));
                 } else {
                  bal -=Integer.parseInt(rs.getString("amount"));
          }
                }
                text += "</html>";
          
                  balance.setText("Your current account balance is Rs"+bal);
               } catch(Exception e){
    System.out.println(e);
}
         mini.setBounds(20,140,400,200);  
          

      setSize(400,600);
      setLocation(20,20);
      getContentPane().setBackground(Color.WHITE);
      setVisible(true);
    }
  public static void main(String[] args) {
      new MiniStatement("");
  }
}