
import java.io.FileWriter;
import java.io.IOException;
public class FW {
    public static void main(String args[]) throws IOException {
        FileWriter writer = new FileWriter("example.txt",true);
        writer.write("\nmorning session\n");
        
        writer.close();
    }
}
