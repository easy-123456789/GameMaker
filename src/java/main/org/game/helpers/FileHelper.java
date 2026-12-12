import java.io.File;                  
import java.io.FileNotFoundException; 
import java.util.Scanner;             

public class FileHelper {
  public static String readFile(String filename) {
    Filefile = new File(filename);
    String data = "";
    
    try (Scanner reader = new Scanner(file)) {
      while (reader.hasNextLine()) {
        data += reader.nextLine() + "\n";
        
      }
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    return data;
  }
}
