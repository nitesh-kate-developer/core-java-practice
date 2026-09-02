package exceptionhandling;

public class secondjava 
{
	public  static void main(String[]args)
	{
	int number=9;
	try
	{
		if(number%2==0 &&number%3==0)
		{
			System.out.println(" super number");
			
		}
		else
		{
			throw new Exception(" not super number");
		}
	}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		
		}
	}
}
	
