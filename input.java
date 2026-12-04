import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class input {
    public static void main(String[] args) throws IOException {
        String path1 = "D:\\filehandling\\input.txt";
        String path2 = "D:\\filehandling\\output.txt";
        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);
        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("file handling");
        fis.close();
        fos.close();
    }

}
