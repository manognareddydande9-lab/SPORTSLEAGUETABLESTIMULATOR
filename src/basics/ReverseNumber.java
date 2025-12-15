package basics;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter an integer to reverse: ");
		        int number = sc.nextInt();
		        int reversed = 0;

		        while (number != 0) {
		            int digit = number % 10;       // Get last digit
		            reversed = reversed * 10 + digit; // Append digit
		            number /= 10;                  // Remove last digit
		        }

		        System.out.println("Reversed number: " + reversed);
		        sc.close();
		    }
		}

