package basics;

import java.util.Scanner;

public class FactorialDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char ch='y';
		while(ch!='n' || ch!='N')
		{
		System.out.println("Enter n value");
		int n=sc.nextInt();
		int fact=1;
		         for(int i=1; i<=n; i++)
			     fact*=i;
		         System.out.println("factorial of "+n+"is :"+fact);
		         System.out.println("Do you want to continue (y/n):");
		         ch=sc.next().charAt(0);
	}
	sc.close();
	System.out.println("Last line");
    }
}

