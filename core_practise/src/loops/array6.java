package loops;

public class array6 {
	public static void main(String args[]) {
		int[]arr= {1,5,10,6};
		int num=0;
		for(int i=0;i<arr.length; i++) {
			if(arr[i]> num) {
				
				num=arr[i];
			}
		}
		System.out.println(num);
	}
}
		
		
