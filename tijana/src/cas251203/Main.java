package cas251203;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	
		// TODO Auto-generated method stub
	    //moramo ovdje da pozovemo fju
		Scanner input= new Scanner(System.in);
		System.out.println("Unijeti dva cijela broja");
		int x= input.nextInt();
		int y= input.nextInt();
		stampaSumu(x, y);
		int h = sumaCifara(x);
		if (h%2==0) {
			System.out.println("Suma cifara je paran broj");
		}
		
	}
	
	public static void stampaSumu(int a, int b) {
		int s= a + b;
		System.out.println("Suma brojeva " +a+ " i " +b+ " je " + s );
	}

	public static int sumaCifara(int n) {
		int s=0;
		while (n>0) {
			s+= n%10;
			n/=10;
		}
		return s;
	}
}
