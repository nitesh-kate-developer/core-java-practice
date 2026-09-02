package loops;

public class arraymatrix {

	public static void main(String[] args) {
		int[][] arr=new int[3][3];
		
	 arr[0][0]=1;
	 arr[ 0][1]=0;
	 arr[0][2]=0;
	 
	 arr[1][0]=0;
	 arr[1][1]=1;
	 arr[1][2]=0;
	 
	 arr[2][0]=0;
	 arr[2][1]=0;
	 arr[2][2]=1;
	 
	 boolean onecheck=true;
	 boolean zerocheck=true;
	 
	 for(int i=0; i<2; i++)
	 {
		for(int j=0; j<2; j++)
		{
			if(i==j)
			{
				if(arr[i][j]!=1) 
				{
					onecheck=false;
				}
			}
	else
				{
					if(arr[i][j]!=0)
					{
						zerocheck=false;
					}
				}
	 
		
	 
				if(onecheck&&zerocheck)
				{
				
					System.out.println("idenity matrix");
				}
				
			
					else
					{
						System.out.println("simple matrix");
					}
			}
		}
	 }
	}

			 

				
	


	

	


				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
		

