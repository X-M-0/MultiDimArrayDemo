import java.io.File;
import java.io.IOException;


public class CreateFile {

    public static void main(String[] args) throws IOException {
        File file = new File("D:\\file\\itheima.txt");
        if (file.exists()) {
            System.out.println("itheima.txt already exists:" + file.delete());
        } else {
            System.out.println("itheima.txt not exists:" + file.createNewFile());
        }

        File file2 = new File("D:\\file\\aaa");
        System.out.println(file2.mkdir());

        File file3 = new File("D:\\file\\aaa\\Hello.docx");
        if (file3.exists()) {
            System.out.println(file3.delete());
        } else {
            System.out.println("Hello.docx created in aaa folder:" + file3.createNewFile());
        }
    }
}

