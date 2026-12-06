package org.array;

public class LargestElement {
	public static void main(String[] args) {
		int large[] = {100,70,25,300,500};
		int max = large[0];
		for (int num:large) {
			if (num>max)
				max=num;
		}
        System.out.println("Largest element: " +max);
	}

}
