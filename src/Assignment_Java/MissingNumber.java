package Assignment_Java;

import java.util.*;

public class MissingNumber {

	public static void main(String[] args) {
		
		int N=10;
		
		List<Integer> list= Arrays.asList(1, 2, 4, 6, 7, 9);
		List<Integer> result= new ArrayList<>();
		
		for(int i=1;i<N;i++) 
		{
			result.add(i);
		}
		
		for(Integer num:list)
		{
			result.remove(num);
		}
		System.out.println(result);
	}

}
