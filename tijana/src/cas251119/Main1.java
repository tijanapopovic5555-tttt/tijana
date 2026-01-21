package cas251119;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		
		
		// 6.zadatak
		
		Scanner input = new Scanner(System.in);
		
		
		System.out.println("Unesi dva broja ");
		int A= input.nextInt();
		int B= input.nextInt();
		
		if (A<B) {
		for ( int i=A+1 ; i<B ; i++ ) {
			if (i%3==0) {
				System.out.print(i + " ");
			}
		}
      
		
	}else if (B<A) {
		for ( int i=B+1 ; i<A ; i++ ) {
			if (i%3==0) {
				System.out.print(i + " ");
	}

}
}
		
	    // 7.zadatak
		System.out.println(" unesi broj ");
		int N= input.nextInt();
		int y;
		for (int i=1 ; i<=N ; i++) {
			y= (int) Math.pow(i , 2);
			System.out.print(y + " ");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		}
		
}