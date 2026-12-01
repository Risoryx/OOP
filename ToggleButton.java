import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class ToggleButton {
    public static void main(String args[]){
    JFrame frame=new JFrame("The Biggest Window ever");
    frame.setSize(400,600);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new FlowLayout());
    JToggleButton tb=new JToggleButton("Click me");
    JLabel label=new JLabel("Button is currently inactive");

    tb.addItemListener(new ItemListener(){                                    // Using anonymous inner class for ItemListener. Please remember syntax
        public void itemStateChanged(ItemEvent e){                            // Don't forget to add the public void. Remember itemStateChanged and the rest of the syntax
            if (tb.isSelected()){
                label.setText("Button has been pushed in");
            }
            else{
                label.setText("Button has been released");
            }
        }
    });                                                                      // Semicolon is for terminating the tb.addItemListener command
    frame.add(tb);
    frame.add(label);
    frame.setVisible(true);
    }
}
