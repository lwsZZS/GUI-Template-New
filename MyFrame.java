import javax.swing.*;
import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;

public class MyFrame extends JFrame{

//MyFrame is the subclass or child class; JFrame is the parent class or super class

MyFrame(){
// Your code here.
// JFrame = GUI window to add components to
this.setSize(450,450); //sets x and y dimension of the frame
this.setTitle("Jframe title goes here!"); //Sets the the title of the frame
this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//exits the application when the frame is done
this.setResizable(resizable:false); //we don't want frame size to change
this.setVisible(true);

ImageIcon image = new ImageIcon("cat.jpeg.webp"); //this is the image that will be in the title frame
this.setIconImage(image.getImage()); //sets the image into the title frame
this.getContentPane().setBackground(Color.green); //sets the background color

	
}
	}
