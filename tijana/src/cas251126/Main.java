package cas251126;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// stampa najvecu cifru unijetog broja
		
		Scanner input= new Scanner(System.in);
        
		System.out.println("Unijeti broj");
		int n= input.nextInt();
		int max=0;
		int b=n;
		int x=n;
		while (n>0) {
			int c= n%10;
			n= n/10;
			if (c>max) {
				max=c;
			}
		}
	    System.out.println("Najveca cifra unijetog broje je: " + max );
	    
	    //stampa parne cifre unijetog broja
	    
	    while (b>0) {
	    	int k= b%10;
	    	b=b/10;
	    	
	    	if (k%2==0) {
	    		System.out.print("Parne cifre su:" +k+ " ");
	    		
	    	}
	    }
	    
	//stampa da li je broj hemingov(djeljiv samo sa 2 3 i 5)
	    
	    while (x%2==0) {
	    	x=x/2;
	    }
	    while (x%3==0) {
	    	x=x/3;
	    }
	    while (x%5==0) {
	    	x=x/5;
	    }
	    if (x==1) {
	    	System.out.print("Unijeti broj jeste Hemingov");
	    }else {
	    	System.out.print("Unijeti broj nije Hemingov");
	    }
}
}
