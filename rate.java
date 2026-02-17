import javax.swing.*;
import java.awt.event.*;
import java .awt.*;
public class rate
{
public static void main (String [] args)
{
JFrame f=new JFrame();
f.setSize(500,400);
f.setLayout(null);
f.setVisible(true);
JLabel l=new JLabel("product quantity:");
l.setBounds(50,50,200,100);
f.add(l);
JTextField t=new JTextField();
t.setBounds(220,70,100,50);
f.add(t);
JLabel l1=new JLabel("enter the rate:");
l1.setBounds(50,120,100,100);
f.add(l1);
JTextField t1=new JTextField();
t1.setBounds(220,140,100,50);
f.add(t1);
JButton b=new JButton("calculate");
b.setBounds(220,200,100,50);
f.add(b);
JLabel l2=new JLabel(" amount: ");
l2.setBounds(50,250,100,100);
f.add(l2);
JLabel l3=new JLabel("18% GST: ");
l3.setBounds(50,300,100,100);
f.add(l3);
JLabel l4=new JLabel(" Gross amount: ");
l4.setBounds(50,350,100,100);
f.add(l4);
b.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e)
{
float p1,p2,GST,Amount,GA;
p1=Integer.parseInt(t.getText());
p2=Integer.parseInt(t1.getText());
Amount=(p1*p2);
GST=(Amount*18)/100;
GA=Amount-GST;
l2.setText("Amount: " +String. valueOf(Amount));
l3.setText("GST: " +String. valueOf(GST));
l4.setText("GA: " +String. valueOf(GA));
}
});
}
}
