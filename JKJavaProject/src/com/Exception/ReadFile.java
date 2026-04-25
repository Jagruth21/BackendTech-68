package com.Exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) {
		System.out.println("********************");

		File f = new File("C:\\Users\\lalit\\FILECONNECTION\\JVM.txt");
		try {
			FileReader fr = new FileReader(f);
			try {
				int a = fr.read();
				while(a!=-1) {
					System.out.print((char)a);
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					a=fr.read();
				}
				
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
