package cas251201;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input= new Scanner(System.in);
		System.out.println("Unijeti broj");
		int n= input.nextInt();
		int i=1;
		int S=0;
		while (i<=n/2) {
			if (n%i==0) {
				S+=i;
				
			}
			i++;
			
		}
		if (S==n) {
			System.out.println( " broj jeste savrsen");
		}else {
			System.out.println(" broj nije savrsen");
		}
	}

}
