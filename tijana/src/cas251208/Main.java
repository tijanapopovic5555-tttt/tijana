package cas251208;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		System.out.println("Unesi prvi broj");
		int x= input.nextInt();
		System.out.println("unijeti operaciju");
		String op= input.next();
		System.out.println("unijeti drugi broj");
		int y = input.nextInt();
		kalkulator(x, y, op);
		
		input.close();
		}
		
  
	//napisati funkciju kalkulator, stampa rezultat
		
	public static void kalkulator(int a, int b, String op) {
		double s;
		
		
		switch (op) {
		case "+" :
			s= a + b;
			break;
			
		case "-" :
			s= a - b;
			break;
			
		case "*" :
			s = a*b;
			break;
			
		case "/" :
			if (b==0) {
				System.out.println("nemoguce dijeliti sa nulom");
				return;// to prekida fju, pa se ovo dolje nece izvrsiti
			}//a pretvaram u double tipa 1.0
			s= (double )a/b;  //double ima prioritet prvo ce pretvoristi a u dobule
			s= (double)Math.round(s*100)/100;
			break;// prekida 
			default://sve ostalo
				System.out.println("Nepravilna operacija");
				return;
		}
		
		System.out.println(a + op + b +"="+ s);
			
		
	}

}
