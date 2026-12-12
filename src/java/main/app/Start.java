package app;

import javax.swing.*;
import java.awt.*;
import org.gamemaker.helpers.*;
public class Start {
  public static void main(String[] args){
    SwingUtilities.invokeLater(() -> new Start().start());
  }
  public void start(){
    JFrame frame = new JFrame();
    JTextArea field = new JTextArea(10, 40);
    JButton b = new JButton("Compile + Run");
    String code = "";
    b.addActionListener(e -> {
      FileHelper.writeFile("game.java", field.getText());
    });
    frame.add(b);
    frame.add(field);
    frame.setVisible(true);
  }
  
}
