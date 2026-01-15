import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DemoFileRead {

    public static void main(String[] args) {
        FileInputStream fis = null;   // Step 1: Declare reference

        try {
            // Step 2: Try to open the file "readme.txt"
            fis = new FileInputStream("readme.txt");
            int data =fis.read();
            
            while(data!=-1) {
            	System.out.print((char)data);
            	data =fis.read();
            }
            System.out.println();
            System.out.println("File opened successfully!");
            
        } 
        catch (FileNotFoundException e) {
            // Step 3: Handle exception if file is not found
            System.out.println("File not found!");
            e.printStackTrace(); // prints full stack trace for debugging
        }
        catch(IOException e) {
        	e.printStackTrace();
        }
        finally {
        	try {
				fis.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        
    }
}
