import javax.swing.*;
import java.awt.*;                    //Necessary because FlowLayout is a part of AWT and not Swing.
import java.awt.event.*;



public class SquareTest {                                       //Remember file name must match name of the file's public class which is in this case SquareTest. So file name must be SquareTest.java
    public static void main(String args[]){
        JFrame frame=new JFrame("Square and cube");
        frame.setSize(300,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField text1=new JTextField(20);
        JLabel label1=new JLabel("Enter number");
        JTextField text2=new JTextField(20);
        JLabel label2=new JLabel("Square");
        JTextField text3=new JTextField(20);
        JLabel label3=new JLabel("Cube");
        JButton btn=new JButton("Calculate");

        btn.addActionListener(new ActionListener(){                                                   // Anonymous inner class for ActionListener
            public void actionPerformed(ActionEvent e){
                int a=Integer.parseInt(text1.getText());
                int b=a*a;
                int c=a*a*a;
                text2.setText(String.valueOf(b));                                                    //text2.setText(b);   This is wrong because setText requires the value to be passed to be String. Int value will cause error.
                text3.setText(String.valueOf(c));                                                    // String.valueOf() is what we use to convert int into String. You can also use text2.setText(Integer.toString(b));

            }
        });
        frame.add(label1);                                                                          // Remember components will be arranged in the order that they are added to the frame.
        frame.add(text1);
        frame.add(label2);
        frame.add(text2);
        frame.add(label3);
        frame.add(text3);
        frame.add(btn);
        frame.setVisible(true);

    }
}


/*int b = 25;
String s = "" + b;

This also works for setText() because Java performs string concatenation and converts 25 into a string. */