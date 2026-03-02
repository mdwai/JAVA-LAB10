//1. Aim of the program -Design a registration form using Swing with following
// components on it – Label, Textbox, Text area, Checkbox, Radio button and Button, Image.
import java.awt.*;
import javax.swing.*;
public class RegistrationForm
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Registration Form");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 25);
        frame.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 25);
        frame.add(nameField);
        // Other components...
        frame.setVisible(true);
    }
}