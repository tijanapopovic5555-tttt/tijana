package cas251027;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
	//napisati program kojim stampa povrsinu pravouhglog trougla ya unesene katete
		
		Scanner input = new Scanner(System.in);
		
		int a=19, b=7;
		double p, o;
		
		System.out.println("unijeti katete (int):");
		a= input.nextInt();
		b= input.nextInt();
		
		
		double c = Math.sqrt(Math.pow(b, 2)+ Math.pow(a, 2)) ;
		System.out.println ("c=" + c);
		
		c=(double) Math.round(c*100)/100;
		System.out.println("c="+c );
			
		p= (double)(a * b)/2;
		o= a + b + c ;
		
		System.out.println("povrsina je " + p );
		System.out.println("obim je " + o);
		
		
	
		
	
	
	}

}
