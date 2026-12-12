package game.tool;

import java.io.File;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class ConfigXml {
    public static String readVersion() throws Exception {
      Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new File("config.xml"));

      NodeList elements = document.getElementsByTagName("x");
      String ver = elements.item(0).getTextContent();
      return ver;
    }
}
