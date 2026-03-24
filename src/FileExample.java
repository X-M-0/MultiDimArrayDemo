import java.io.File;
public class FileExample {

    public static void main(String[] args) {
        File file = new File("src\\example.txt");
        System.out.println(file.exists());
        System.out.println(file.isFile());
        System.out.println(file.isAbsolute());
        System.out.println(file.getName());
        System.out.println(file.length() + " bytes");
        System.out.println(file.getPath());
        System.out.println(file.getAbsolutePath());
    }
}
