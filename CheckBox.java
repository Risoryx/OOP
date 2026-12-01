import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CheckBox {
    public static void main(String args[]){
    JFrame frame=new JFrame("Risoryx");
    frame.setSize(400,600);
    frame.setLayout(new FlowLayout());
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    JCheckBox c1=new JCheckBox("Reading");
    JCheckBox c2=new JCheckBox("Studying");
    JCheckBox c3=new JCheckBox("Playing");
    JLabel label=new JLabel("No activity is currently being performed");

     c1.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {

                String activity = "";

                if (c1.isSelected())
                    activity += "Reading ";

                if (c2.isSelected())
                    activity += "Studying ";

                if (c3.isSelected())
                    activity += "Playing ";

                if (activity.isEmpty())
                    label.setText("No activity is currently being performed");
                else
                    label.setText("Risoryx is currently: " + activity);
            }
        });

        c2.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {

                String activity = "";

                if (c1.isSelected())
                    activity += "Reading ";

                if (c2.isSelected())
                    activity += "Studying ";

                if (c3.isSelected())
                    activity += "Playing ";

                if (activity.isEmpty())
                    label.setText("No activity is currently being performed");
                else
                    label.setText("Risoryx is currently: " + activity);
            }
        });

        c3.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {

                String activity = "";

                if (c1.isSelected())
                    activity += "Reading ";

                if (c2.isSelected())
                    activity += "Studying ";

                if (c3.isSelected())
                    activity += "Playing ";

                if (activity.isEmpty())
                    label.setText("No activity is currently being performed");
                else
                    label.setText("Risoryx is currently: " + activity);
            }
        });

   

    frame.add(c1);
    frame.add(c2);
    frame.add(c3);
    frame.add(label);
    frame.setVisible(true);
}
}



/*
 c1.addItemListener(new ItemListener(){
        public void itemStateChanged(ItemEvent e){
            if (c1.isSelected()){
                label.setText("Risoryx is currently reading");
            }
        }
    });

    c2.addItemListener(new ItemListener(){
        public void itemStateChanged(ItemEvent e){
            if (c2.isSelected()){
                label.setText("Risoryx is currently studying");
            }
        }
    });

    c3.addItemListener(new ItemListener(){
        public void itemStateChanged(ItemEvent e){
            if (c3.isSelected()){
                label.setText("Risoryx is currently playing");
            }
        }
    });

    The above code has a logic error. What happens if you select Reading and then select Studying without deselecting Reading?
    The label will say: "Risoryx is currently studying"   Even though both checkboxes are selected!
    This is because the code only checks whether the checkbox that triggered the event is selected. It doesn't check the state of the other checkboxes.


    Also you can do the correct logic using a single listener also like demonstrated below
     ItemListener listener = new ItemListener() {
            public void itemStateChanged(ItemEvent e) {

                String activity = "";

                if (c1.isSelected())
                    activity += "Reading ";

                if (c2.isSelected())
                    activity += "Studying ";

                if (c3.isSelected())
                    activity += "Playing ";

                if (activity.isEmpty())
                    label.setText("No activity is currently being performed");
                else
                    label.setText("Risoryx is currently: " + activity);
            }
        };

        c1.addItemListener(listener);
        c2.addItemListener(listener);
        c3.addItemListener(listener);


Obviously using a single listener simplifies the code a lot. Helps avoid duplication

*/