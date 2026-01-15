import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileCopy {

    public static void main(String[] args) {
        FileInputStream fis = null;
        FileOutputStream fos = null;

        try {
            fis = new FileInputStream("readme.txt");       // source file
            fos = new FileOutputStream("copyread.txt");    // destination file

            int data=fis.read();
            while (data != -1) {
                fos.write(data);      
                data = fis.read();// write byte to output file
                System.out.print((char) data);  // print content on console
            }

            System.out.println("\nFile copied successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Error during file copy!");
            e.printStackTrace();
        } finally {
            try {
                if (fis != null) fis.close();
                if (fos != null) fos.close();
                System.out.println("Streams closed successfully.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
