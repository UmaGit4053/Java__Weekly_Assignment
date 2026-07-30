package Assignment_Java;

public class CountDigits_Assignment {

	public static void main(String[] args) {
		
		
		int count=0; // to use keep tracking
		
		for (int num = 987654;num>0;num=num/10)
		{
			
			count ++; // increase the count untill the num became the zero value
			
		}
		
//		int num = 987654;
//		for (;num>0;) {
//			
//			count++;
//			num=num/10;
//		}
		System.out.println("Number of digits = "+count);
		
	}

}
