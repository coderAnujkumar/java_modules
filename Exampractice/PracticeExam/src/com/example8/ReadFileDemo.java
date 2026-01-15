package com.example8;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;



public class ReadFileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileInputStream fis = null;   // Step 1: Declare reference
		try {
			fis =new FileInputStream("data.txt");
			int data=fis.read();
			while(data!=-1){
				System.out.print((char)data);
            	data =fis.read();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
