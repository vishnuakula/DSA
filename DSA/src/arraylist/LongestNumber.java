package arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class LongestNumber {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList(Arrays.asList(1,2,3,4,5,6,7));
		int max = list.get(0);
		for(int n : list) {
			if(n> max) {
				max = n;
			}
		}
		System.out.println("Largest number is : "+max);

	}

}
