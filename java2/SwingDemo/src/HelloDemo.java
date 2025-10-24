import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HelloDemo extends JFrame{
    private JPanel panelMain;
    private JTextField txtName;
    private JButton btnClick;

    public HelloDemo() {
        btnClick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(btnClick,txtName.getText()+" Hello!");
            }
        });
    }

    public static void main(String[] args) {
        //now our main method has been added now we will be writing few lines which will display our frame
        HelloDemo h=new HelloDemo();
        //make object next write name of the panel
        h.setContentPane(h.panelMain);
        h.setTitle("Hello");
        h.setBounds(600,200,300,400); //change location and w and h of frame
//        h.setSize(300,400); w and h of frame
        h.setVisible(true); //without this frame will not be visible
        h.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //to close when pressed cross btn
    }
}
