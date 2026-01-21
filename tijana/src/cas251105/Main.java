package cas251105;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		// stampa apsolutnu vrijednost unijetog broja
		
		Scanner input = new Scanner(System.in);
		
		System.out.println(" Unijeti cijeli broj: ");
		
		int x = input.nextInt();
		int y = x ;
		
		if (x>=0) {
			System.out.println("|"+y+"|=" + x);
		} 
		
		else {
			x=-x; 
			System.out.println("|"+y+"|=" + x);
		}
		
		
		
		// unose se dva broja i aritmeticka operacija u zavisnosti od unesene operacije  izvrsava se odgovarajuca operacija(+, -, *, / )
		
		System.out.println( " Unijeti dva cijela broja ");
		char o;
		int a = input.nextInt();
		int b = input.nextInt();
		int c;
		System.out.println("Unijeti operaciju ( +, -, *, / )");
		o = input.next().charAt(0);
		
		if (o=='+') {
			c= a + b ;
			System.out.println( a + "+" + b+ "=" +c );
		}
		else if (o== '-') {
			c = a - b ;
			System.out.println( a + "-" +b+ "=" + c);
		}
		
		else if (o== '*') {
			c = a*b ;
			System.out.println( a + "*" + b+ "=" +c);
		}
		
		else if (o== '/') {
			c= a/b ;
			System.out.println( a + "/" + b + "=" + c);
		}
		else {
			System.out.println(" Nepostojeca operacija ");
		}
		
		
	  
	}

}
