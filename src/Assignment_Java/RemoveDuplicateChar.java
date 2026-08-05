package Assignment_Java;

import java.util.*;

public class RemoveDuplicateChar {

	public static void main(String[] args) {
		
		String str="programming";
		
		// Using Set to store unique characters
		Set<Character> set= new HashSet<>();
		
		// Store the final string
		StringBuilder result=new StringBuilder();
		
		
		for(char ch:str.toCharArray()) 
		{
			if(!set.contains(ch))
			{
				set.add(ch); // first add unique char in set
				result.append(ch); // then add charater
			}
			
		}
		
		System.out.println("Original String : "+str);
		System.out.println("removed duplicate String : "+result);
		
		
	}

}
