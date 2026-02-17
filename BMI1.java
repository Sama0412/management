import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
class BMI1
{
public static void main(String args[])
{
JFrame f = new JFrame("BMI");
f.setSize(1000,1000);
JLabel l1 = new JLabel("enter height in (kg)");
l1.setBounds(50,50,200,30);
f.add(l1);
JTextField t1 =new JTextField();
t1.setBounds(200,50,100,30);
f.add(t1);
JLabel l2 = new JLabel("enter height in (m^2)");
l2.setBounds(50,100,200,30);
f.add(l2);
JTextField t2 =new JTextField();
t2.setBounds(200,100,100,30);
f.add(t2);
JButton btn = new JButton("calculate");
btn.setBounds(250,150,100,30);
f.add(btn);
JLabel l3 = new JLabel("BMI:");
l3.setBounds(250,200,100,30);
f.add(l3);
JLabel l4= new JLabel("BMI");
l4.setBounds(250,250,100,30);
f.add(l4);
JLabel l5= new JLabel("RESULT:");
l5.setBounds(250,300,100,30);
f.add(l5);
JLabel l6= new JLabel("RESULT");
l6.setBounds(250,350,100,30);
f.add(l6);
btn.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
float n1,n2;
n1=Float.valueOf(t1.getText());
n2=Float.valueOf(t2.getText());
DecimalFormat dcf = new DecimalFormat("0.00");
String s=String.valueOf(dcf.format((n1/(n2*n2))));
l4.setText(s);
float ans= Float.valueOf(s);
if(ans<18.5)
{
l6.setText("UNDERWEIGHT");
}
else if(ans>18.5 && ans<=24.9)
{
l6.setText("NORMAL/ACCEPTABLE");
}
else if(ans>25 && ans>=29.9)
{
l6.setText("OVERWEIGHT");
}
else if(ans>=30 && ans<=34.9)
{
l6.setText("MEDICALLY OBSESE 1");
}
else if(ans>=35 && ans<=39.9)
{
l6.setText("MEDICALLY OBSESE 2");
}
else if(ans>=30 && ans<=34.9)
{
l6.setText("MEDICALLY OBSESE 1");
}
else
{
l6.setText("EXTREAME OBESITY 3");
}
}
});
f.setLayout(null);
f.setVisible(true);
}
}