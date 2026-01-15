package com.example8;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFileDemo {

    public static void main(String[] args) {

        try {
            // Step 2: Create OutputStream object
            FileOutputStream fos = new FileOutputStream("data.txt");

            // Step 3: Write data
            fos.write(65);  // A
            fos.write(66);  // B
            fos.write(67);  // C

            // Step 4: Close file
            fos.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
