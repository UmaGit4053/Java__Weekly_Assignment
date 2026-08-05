package Assignment_Java;

public class SumofNumberString {

	public static void main(String[] args) {
		
		String str="10,20,30,40";
		String[] numbers = str.split(",");
		
		int sum=0;
		
		for(String num:numbers) 
		{
			sum=sum+Integer.parseInt(num);
		}
		
		System.out.println(sum);
				
	}

}
