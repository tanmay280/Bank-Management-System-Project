package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener
{
    JLabel label1,label2,label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JButton button1,button2,button3;
    Login()
    {
        super("Bank Management System");

        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("icon/bg.jpg"));
        Image iii2 = iii1.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel background=new JLabel(iii3);
        background.setBounds(0,0,850,480);
        add(background);
        background.setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel bankimage=new JLabel(i3);
        bankimage.setBounds(350,25,100,100);
        background.add(bankimage);



        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icon/card.jpg"));
        Image ii2 = ii1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel cardimage=new JLabel(ii3);
        cardimage.setBounds(630,350,100,100);
        background.add(cardimage);


        label1=new JLabel("Welcome To Atm System ");
        label1.setForeground(Color.black);
        label1.setFont(new Font("Georgia",Font.BOLD,38));
        label1.setBounds(180,125,550,40);
        background.add(label1);

        label2=new JLabel("Card No");
        label2.setFont(new Font("Railway",Font.BOLD,28));
        label2.setForeground(Color.white);
        label2.setBounds(150,190,375,30);
        background.add(label2);

        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("Arial",Font.BOLD,14));
        background.add(textField2);


        label3=new JLabel("Pin No");
        label3.setFont(new Font("Railway",Font.BOLD,28));
        label3.setForeground(Color.white);
        label3.setBounds(150,250,375,30);
        background.add(label3);

        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new Font("Arial",Font.BOLD,40));
        background.add(passwordField3);


        button1=new JButton("Sign In");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.black);
        button1.setBackground(Color.cyan);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        background.add(button1);


        button2=new JButton("Clear");
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.black);
        button2.setBackground(Color.cyan);
        button2.setBounds(430,300,100,30);
        button2.addActionListener(this);
        background.add(button2);

        button3=new JButton("Sign Up");
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.black);
        button3.setBackground(Color.cyan);
        button3.setBounds(300,350,230,30);
        button3.addActionListener(this);
        background.add(button3);


        label2=new JLabel("-Project By Tanmay Jangam");
        label2.setForeground(Color.black);
        label2.setFont(new Font("Lucida Calligraphy",Font.BOLD,10));
        label2.setBounds(65,380,200,20);
        background.add(label2);







        setLayout(null);
        setSize(850,480);
      setLocation(400,100);
      setUndecorated(true);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {


        try{
            if(e.getSource()==button1)
            {
                Con c=new Con();
                String cardno=textField2.getText();
                String pin=passwordField3.getText();
                String q="select * from login where card_number='"+cardno+"' and pin='"+pin+"'";
                ResultSet resultSet=c.statement.executeQuery(q);
                if(resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card no or Pin");
                }


            }else if(e.getSource()==button2)
            {
                textField2.setText("");
                passwordField3.setText("");
            } else if (e.getSource()==button3) {
                new Signup();
                setVisible(false);
            }
        }
        catch(Exception E)
        {
            E.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        new Login();
    }
}
