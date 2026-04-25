package com.StringHandling;

public class Re_Arrange {

	public static void main(String[] args) {
		String str = "going2 to3 school4 iam1";
		String[] str1 = str.split(" ");
		String[] str2 = new String[str1.length];
		for (String word : str1) {
			char pos = word.charAt(word.length() - 1);
			String remain = word.substring(0, word.length() - 1);
			int num = Integer.parseInt(pos + "");
			str2[num-1]=remain;			
		}
		for(String str4:str2) {
			
			System.out.print(str4.toUpperCase()+" ");
		}
	}
}
