import javax.swing.*;
import java.awt.*;
import org.gamemaker.helpers.*;
public class Start {
  public static void main(String[] args){
    new Start().start();
  }
  public void start(){
    Jframe frame = new Jframe();
    JTextField field = new JTextArea(10, 40);
    JButton b = new JButton("Compile + Run");
    String code = "";
    b.addActionListener(e -> {
      FileHelper.writeFile("game.java", feild.getText());
    });
    frame.add(b);
    frame.add(field);
  }
  
}
