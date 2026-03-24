import java.io.*;
import java.io.IOException;
public class Example15 {

    public static void main(String[] args) throws IOException {
        BufferedInputStream bis = 	new BufferedInputStream(new FileInputStream("src\\testo.txt"));
        BufferedInputStream bos = new BufferedInputStream(new FileOutputStream("src\\test06copy.txt"));
        byte[] bytes = new byte[1024];
        int len;
        while ((len = bis.read(bytes)) != -1) {
            bos.write(bytes, 0, len);
        }
        bis.close();
        bos.close();
    }
}
