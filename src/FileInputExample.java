import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class FileInputExample {

    public static void main(String[] args) {
        try {
            FileInputStream in = new FileInputStream("src\\test01.txt");
            int b;
            while (true) {
                b = in.read();
                if (b == -1) {
                    break;
                }
                System.out.println(b);
            }
            in.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
