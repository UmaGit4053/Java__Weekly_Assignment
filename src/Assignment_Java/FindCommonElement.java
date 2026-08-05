package Assignment_Java;

import java.util.*;

public class FindCommonElement {

	public static void main(String[] args) {

		
	      // Create first list
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);

        // Create second list
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);

        // Create a HashSet to store common elements
        // HashSet automatically removes duplicates
        Set<Integer> result = new HashSet<>();

        // Read each element from list1
        for (Integer num : list1) {

            // Check whether the current element exists in list2
            if (list2.contains(num)) {

                // If yes, add it to the HashSet
                result.add(num);
	}

}
	}
}
