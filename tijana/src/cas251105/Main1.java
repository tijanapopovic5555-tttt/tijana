package cas251105;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		
		// za unijeto vrijeme stampa da li sk radi i koja je smjena ili nepravilno vrijeme 8-14 a smjena 14-20 b smjena
		
		Scanner input = new Scanner(System.in);
		System.out.println(" Unijeti vrijeme");
		
		int x= input.nextInt() ;
		
		if ( x>=8 && x<=14) {
			System.out.println(" Skola radi i trenutno je a smjena");
		}
		else if ( x>=14 && x<=20) {
			System.out.println("Skola radi i trenutno je B smjena");
			
		}
		else if ( x>20 && x<8) {
			System.out.println(" skola ne radi");
		}
		else {
			System.out.println(" unijeto nepravilno vrijeme ");
		}

	}

}
