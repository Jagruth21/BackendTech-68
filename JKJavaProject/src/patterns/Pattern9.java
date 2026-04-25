package patterns;

public class Pattern9 {

	public static void main(String[] args) {
		for(int i=0;i<5;i++) {
			
			for(int k=0;k<(5-i);k++) {
				System.out.print(" ");
			}
			int num=1;
			for(int j=0;j<=i;j++) {
				System.out.print(num+" ");
				num=num*(i-j)/(j+1);
			}
			System.out.println();
		}
	}
}


    

