import javax.swing.*;
import java.awt.event.ActionListener;

class Factorial extends JFrame implements ActionListener {
    JLabel l1,l2,l3;
    JTextField t1;
    JButton b1,b2;
    JFrame jf;
    public Factorial(){
        jf = new JFrame("Factorial calculation");
        l1 = new JLabel("Enter any number");
        l2 = new JLabel("Factorial");
        l3 = new JLabel();
        t1 = new JTextField();
        b1= new JButton("OK");
        b2= new JButton("Exit");

        jf.setLayout(null);
        l1.setBounds(50,100,100,25);
        t1.setBounds(250,100,100,25);

        l2.setBounds(50,125,175,25);
        l3.setBounds(250,125,100,25);

        b1.setBounds(50,150,100,25);
        b2.setBounds(250,150,100,25);



    }
}