import java.io.*;
public class Example14 {

    public static void main(String[] args) throws IOException {
        Reader reader = new FileReader("src\\test05.txt");
        Writer writer = new FileWriter("src\\test05copy.txt");
        reader.transferTo(writer);
        reader.close();
        writer.close();
        System.out.println("Done!");
    }
}
