package array_programs;

import java.util.Arrays;

public class rotateArrayByTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rotationArray(new int[] {1,2,3,4,5}, 3);
	}
	
	public static void rotationArray(int[] arr, int target) {
		int[] temp = new int[arr.length];
		int j = 0;
		int k = 0;
		for(int i = target+1; i<arr.length; i++) {
			temp[j] = arr[i];
			j++;
		}
		
		while(target<arr.length) {
			temp[target]= arr[k];
			k++;
			target++;
		}
		
		System.out.println(Arrays.toString(temp));
	}

}
