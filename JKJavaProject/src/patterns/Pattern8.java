package patterns;

public class Pattern8 {

	public static void main(String[] args) {
		int num;
		for (int i = 1; i <= 5; i++) {
			if (i <4)
				num = i;
			else
				num = 5 - i + 1;
			for (int j = 1; j <= 5; j++) {
				if (j == i || j == 5 - i + 1)
					System.out.print(num + " ");
				else
					System.out.print(" ");
			}
			System.out.println();
		}
	}

}
