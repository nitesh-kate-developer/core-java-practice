package loops;

public class array9 {
	public static void main(String args[]) {
		int[]arr= {-10,-1,-7,-100};
		int num=2147483;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<num)
			{
				num=arr[i];
			}
		}
		System.out.println(num);
	}
}

