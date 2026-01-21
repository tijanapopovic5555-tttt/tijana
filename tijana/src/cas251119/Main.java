package cas251119;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		
		// 1.zadatak
		
		for( int i=1 ; i<=100 ; i++) {
			System.out.print( i+ " ");
			
		}
        System.out.println ( );
		
        // 2.zadatak
		
		for( int i=1 ; i<=50 ; i++) {
			if (i%2==0) {
				System.out.print( i + " ");
			}
		}
	    System.out.println(  );
		
	    // 3.zadatak
		Scanner input = new Scanner(System.in);
		System.out.println(" Unijeti cijeli broj");
		int N=  input.nextInt();
		int S=0;
		for ( int i=1 ; i<=N ; i++) {
			S+=i;
			
		}
			System.out.println( " Suma je: " + S);	
	
			
		// 4.zadatak
		System.out.println(" unijeti cijeli broj");
		int M = input.nextInt();
		int P=1;
		for (int m=1 ; m<=M ; m++ ) {
			P=m*P;
			}
		System.out.println("Proizvod je:" + P);
		System.out.println(  );
		
		//5.zadatak
		System.out.println(" unijeti cijeli broj");
		int O = input.nextInt();
		int br;
		for  (br=0 ; O!=0 ; O=O/10) {
			br++;
		}System.out.println( br );
		
	
		
	}
	

}
