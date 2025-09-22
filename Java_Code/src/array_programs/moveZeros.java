package array_programs;

import java.util.Arrays;

public class moveZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		moveZerosToLeft(new int[] {1,2,0,3,0,0,5,6,0,0,9});
	}
	
	public static void moveZero(int[] arr) {
		int k = 0;
		for(int num : arr ) {
			if(num!=0) {
				arr[k] = num;
				k++;
			}
		}
		
		
		int target = arr.length - k;
		while(target>0) {
			arr[k] = 0;
			k++;
			target--;
			
		}
		System.out.println(Arrays.toString(arr));
	}
	
	public static void moveZerosToLeft(int[] arr) {
		int k = arr.length-1;
		for(int i = arr.length-1; i>=0; i--) {
			if(arr[i]!=0) {
				arr[k] = arr[i];
			    k--;
			} 
		}
		while (k >= 0) {
            arr[k] = 0;
            k--;
        
    }
		System.out.println(Arrays.toString(arr));
		
	}

}
