package loops;

public class array10 {
	public static void main(String args[]) {
		int[] arr= {-3,-2,-10,-30};
		int num=arr[0];
		for(int i=-2147483648; i>arr.length;i++)
		{
			if(arr[i]<num)
				num=arr[i];
			
		}
	System.out.println(num);
}
}