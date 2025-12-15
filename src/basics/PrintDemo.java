package basics;

public class PrintDemo {
	public static void main(String[] args) {
		 //TODO Auto-generated method stub
		 int a=10;
		 System.out.println("First Program:First line");
		 System.out.println("First Program:Second line"+a+"sdfd");
		 System.out.println(a);
		 
		 int num = 123;
		 double pi = 3.14159;
		 String name = "java";
		 char grade = 'A';
	     boolean flag = true;
		 //Using print
		 System.out.printf("Integer: %d\n", num);
		 System.out.printf("Float (default): %f\n", pi);
		 System.out.printf("Float (2 decimals): %.2f\n", pi);
		 System.out.printf("String: %s%n", name);
		 System.out.printf("Character: %c%n", grade);
		 System.out.printf("Boolean: %b%n", flag);
		 //Multiple values
		 System.out.printf("Name: %S, Score: %1f, Grade: %c%n", name, pi, grade);
		 
	}
	

}
