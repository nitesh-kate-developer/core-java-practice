package loops;

public class class2 {
public static void main(String[]args)
 {
	int number=15;
	try
	{
	if(number%2==0 && number%3==0)
	{
		System.out.println ("super number");
	}
		else
		{
			throw new Exception("not super number");
		}
	}
		catch(Exception ex)
		{
		ex.printStackTrace();
		//System.out.println(ex.getMessage())
		}
		
	System.out.println("have nice day");
	}
 }
	
		
	

