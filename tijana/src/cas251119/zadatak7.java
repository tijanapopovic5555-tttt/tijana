package cas251119;

import java.util.Scanner;

public class zadatak7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		// 7.zadatak
				int N= input.nextInt();
				int y;
				for (int i=1 ; i<=N ; i++) {
					y= (int) Math.pow(i , 2);
					System.out.println(y);
				}

	}

}
