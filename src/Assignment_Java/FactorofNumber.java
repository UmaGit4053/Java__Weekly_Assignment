package Assignment_Java;

public class FactorofNumber {

	public static void main(String[] args) {
		
		int num=24;
		
		System.out.println("Factors of 24 are : ");
		
		for(int i=1;i<=24;i++) 
		{
			
			if(num%i==0) 
			{
				
				System.out.println(i);
			}
		}

	}

}
