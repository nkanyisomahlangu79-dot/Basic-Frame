package za.ac.tut.ui;

import javax.swing.JFrame;
import java.awt.Color;

public class MyfirstFrame extends JFrame{
    
    public MyfirstFrame(){
        setTitle("My First GUI");
        setSize(200,250);
        setDefaultLookAndFeelDecorated(true);
        setResizable(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setForeground(Color.BLUE);
        setVisible(true);
    }
}
