package arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ExitsOrNot {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7));
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");
		int val = sc.nextInt();
		if(list.contains(val)) {
			System.out.println("The Number is EXIST");
		}else {
			System.out.println("The number is NOT EXIST");
		}

	}

}
