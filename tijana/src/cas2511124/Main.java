package cas2511124;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		// WHILE petlja
		
		//unosimo broj i stampamo koliko ima cifara
		
		System.out.println("unijeti prirodni broj");
		int a= input.nextInt();
		int br=0;
		int n=a;
		while (a>0) {
			a/=10;
			br++;
		}
	     System.out.println( "Broj "  + n + " ima " + br+ " cifara"); 
		
        // stampa sumu cifara broja
	    
	     a=n;
	     int S=0;
	    while (a>0) {
	    	int c= a%10;
	    	S+=c;
	    	a/=10; // a=a/10;
	    }
		System.out.println("Suma cifara broja " + n+ " je " + S);
		
		// stampa najvecu cifru unijetog broja
		// stampa parne cifre unijetog broja
		
		
	}

}
