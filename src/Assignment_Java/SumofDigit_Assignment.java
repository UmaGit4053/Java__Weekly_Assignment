package Assignment_Java;

public class SumofDigit_Assignment {

	public static void main(String[] args) {
		
		
		int sum =0;
		
		for(int num =4567;num>0;num=num/10) // 4567%10 = 7
		{
			sum=sum+(num%10);  // sum=0+7=7 now num value as 456 then started loop again
		}
		
		System.out.println("Sum of digits = "+sum);
	}

}
