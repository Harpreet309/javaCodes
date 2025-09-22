package array_programs;

public class minMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		minMaxArrayElement(new int[] {2,3,6,7,9,8});
	}
	
	public static void minMaxArrayElement(int[] arr) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		
		for(int n : arr) {
			if(n>max) {
				max = n;
			} 
			if(n<min){
				min = n;
			}
		}
		System.out.println("Maximum Value in array is :" + max);
		System.out.println("Minimum Value in array is :" + min);
		
	}

}
