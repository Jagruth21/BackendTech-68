package com.Exception;

import java.io.File;

import java.io.IOException;

import java.util.Scanner;

public class Connectivity {
	
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		
		System.out.println("********************************");
		
		File f=new File("C:\\Users\\lalit\\FILECONNECTION\\JVM1.doc");
		
		try {
			f.createNewFile();
		}catch(IOException e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		
		sc.close();
	}
}