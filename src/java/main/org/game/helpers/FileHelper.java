import java.io.File;                  
import java.io.FileNotFoundException; 
import java.util.Scanner;             
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

package org.gamemaker.helpers;

public class FileHelper {
  public static void writeFile(String filename, String content) {
    try {
      Files.writeString(Path.of(filename), content);
    } catch (IOException e) {
      throw new RuntimeException("Could not write file: " + filename, e);
    }
  }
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
