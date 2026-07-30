package Assignment_Java;

public class FibonacciSeries_Assignment {

	public static void main(String[] args) {
		int previous =0;
		int current =1;
		int next;
		
		// fibonacci series is based on added previous 2 number
		
		System.out.println("First 10 of Fibonacci Series:");
		
		for(int num=1;num<=10;num++) 
		{
			System.out.println(previous);
			
			next = previous+current;
			previous = current;
			current=next;
		}
		
		
	}

}
