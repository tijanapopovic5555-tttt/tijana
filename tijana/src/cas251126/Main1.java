package cas251126;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		
		// prvih n hemingovih brojeva
		
		Scanner input = new Scanner(System.in);
		System.out.println(" Unijeti broj");
		int n= input.nextInt();
		int i;
		int br=0;
		for (i=1;br<n;i++) {
			int a=i;
			while (a%2==0) {
				a=a/2;
			 }
			while (a%3==0) {
				a=a/3;
			}
			while (a%5==0) {
				a=a/5;
			}
			if (a==1) {
				System.out.print(i + " ");
				br++;
			}
		}
		

	}

}
