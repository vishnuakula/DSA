package arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Merge {

	public static void main(String[] args) {
		ArrayList<Integer> a =new ArrayList<>(Arrays.asList(1,2,3));
		ArrayList<Integer> b =new ArrayList<>(Arrays.asList(4,5,6));
		 a.addAll(b);
		 System.out.println(a);
	}

}
