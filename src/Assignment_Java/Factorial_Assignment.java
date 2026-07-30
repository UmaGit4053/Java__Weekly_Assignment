package Assignment_Java;

public class Factorial_Assignment {

	public static void main(String[] args) {

			int num =6;
			int factorial =1;
			
			for(num=6;num>=1;num--) // for(int i=1;i<=num;i++)
			{
				
				factorial=factorial * num;
			}
			
			System.out.println("Factorial of 6"+ " = "+factorial);
			
	}

}
