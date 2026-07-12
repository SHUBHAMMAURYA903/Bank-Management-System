package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

import com.toedter.calendar.JDateChooser;

public class SignupOne extends JFrame implements ActionListener {
    
    JTextField nameTextField, fnameTextField, enameTextField, anameTextField, snameTextField, pnameTextField, cityTextField;
    JButton next;
    JRadioButton male, female, other, married, unmarried;
    JDateChooser dateChooser; 
   long random;

    SignupOne() {
        setLayout(null);

        Random ran = new Random();
             random = (Math.abs(ran.nextLong() % 9000L) + 1000L);

        JLabel formno = new JLabel("APPLICATION FORM NO. " + random);
        formno.setFont(new Font("Raleway", Font.BOLD, 38));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        JLabel persondetail = new JLabel("Page 1: Personal Details");
        persondetail.setFont(new Font("Raleway", Font.BOLD, 22));
        persondetail.setBounds(290, 80, 400, 30);
        add(persondetail);

        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100, 140, 100, 30);
        add(name);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        nameTextField.setBounds(300, 140, 400, 30);
        add(nameTextField);

        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway", Font.BOLD, 22));
        fname.setBounds(100, 190, 180, 30);
        add(fname);

        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        fnameTextField.setBounds(300, 190, 400, 30);
        add(fnameTextField);

        JLabel dob = new JLabel("Date Of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dateChooser = new JDateChooser();
       dateChooser.setBounds(300, 240, 400, 30);
       dateChooser.setBackground(new Color(105, 105, 105));
       add(dateChooser);

        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font("Raleway", Font.BOLD, 22));
        gender.setBounds(100, 290, 180, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 290, 80, 30);
        male.setBackground(Color.white);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450, 290, 120, 30);
        female.setBackground(Color.white);
        add(female);

        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        JLabel email = new JLabel("Email Address:");
        email.setFont(new Font("Raleway", Font.BOLD, 22));
        email.setBounds(100, 340, 180, 30);
        add(email);

        enameTextField = new JTextField();
        enameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        enameTextField.setBounds(300, 340, 400, 30);
        add(enameTextField);

        JLabel marital = new JLabel("Marital Status:");
        marital.setFont(new Font("Raleway", Font.BOLD, 22));
        marital.setBounds(100, 390, 180, 30);
        add(marital);

        married = new JRadioButton("Married");
        married.setBounds(300, 390, 100, 30);
        married.setBackground(Color.white);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450, 390, 120, 30);
        unmarried.setBackground(Color.white);
        add(unmarried);

        other = new JRadioButton("Other");
        other.setBounds(630, 390, 100, 30);
        other.setBackground(Color.white);
        add(other);

        ButtonGroup maritalgroup = new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);

        JLabel address = new JLabel("Address:");
        address.setFont(new Font("Raleway", Font.BOLD, 22));
        address.setBounds(100, 440, 180, 30);
        add(address);

        anameTextField = new JTextField();
        anameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        anameTextField.setBounds(300, 440, 400, 30);
        add(anameTextField);

        JLabel city = new JLabel("City:");
        city.setFont(new Font("Raleway", Font.BOLD, 22));
        city.setBounds(100, 490, 180, 30);
        add(city);

        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        cityTextField.setBounds(300, 490, 400, 30);
        add(cityTextField);

        JLabel state = new JLabel("State:");
        state.setFont(new Font("Raleway", Font.BOLD, 22));
        state.setBounds(100, 540, 180, 30);
        add(state);

        snameTextField = new JTextField();
        snameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        snameTextField.setBounds(300, 540, 400, 30);
        add(snameTextField);

        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font("Raleway", Font.BOLD, 22));
        pincode.setBounds(100, 590, 180, 30);
        add(pincode);

        pnameTextField = new JTextField();
        pnameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        pnameTextField.setBounds(300, 590, 400, 30);
        add(pnameTextField);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.setFont(new Font("Raleway", Font.BOLD, 22));
        next.setBounds(620, 660, 100, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(800, 750);
        setLocation(350, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
      String formno =""+random; 
      String name =nameTextField.getText();
       String fname =fnameTextField.getText();
      String dob =((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
         String gender = null;
         if (male.isSelected()){
            gender ="male";
         } else if (female.isSelected()) {
            gender="female";
         }
         String email =enameTextField.getText();
         String marital = null;
         if(married.isSelected()){
            marital ="Married";
         } else if (unmarried.isSelected()){
            marital ="unmarried";
         } else if (other.isSelected()){
            marital="other";
         }

          String address= anameTextField.getText();
          String city= cityTextField.getText();
          String state= snameTextField.getText();   
          String pin= pnameTextField.getText();

          try {
              if(name.equals(" ")){
                JOptionPane.showMessageDialog(null, "Name is Required");
              } else {
                Conn c = new Conn();
                String query =   "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+state+"','"+pin+"')";

                c.s.executeUpdate(query);
                setVisible(false);
                new Signuptwo(formno).setVisible(true);
              }
          } catch (Exception e) {
            System.out.println(e);
          }
        }
       

    public static void main(String[] args) {
        new SignupOne();
    }
}