package basics;

import java.util.Scanner;

public class greatestarts {

	public static void main(String[] args) {
		try (// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in)) {
			System.out.println("enter the number");
			int num=sc.nextInt();
			if(num>0) {
				System.out.println("num:positive");
			} else if(num<0) {
				System.out.println("num:negative");
			} else {
				System.out.println("num:zero");
			
			}
		}
	}

}
