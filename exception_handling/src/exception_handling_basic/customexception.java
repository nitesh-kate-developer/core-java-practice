 package exception_handling_basic;

public class customexception {
	public static void main(String[]args) {
		String traffic_light="red";
		try
		{
			if(traffic_light.equals("red"))
			{
				throw new RedSignalException();
				
			}
			else if(traffic_light.equals("yellow"))
			{
				throw new YellowSignalException();
			}
			else if(traffic_light.equals("green"))
			{
				throw new GreenSignalException();
			}
				
			else
			{
			
			
					System.out.println("signal is not working");
				}
		}
				catch(Exception ex)
				{ex.printStackTrace();
				
				
			}
		
		finally
		{
			
System.out .println("follw traffic rule")
	}
}
class RedSignalException extends  Exception
{
public RedSignalException();
{
	super("Red signal hai re baba!");
}
}
class YellowSignalException extends Exception
{
	public  YellowSignalException();
{
	super("slow down re baba!");
}
}	
 class GreenSignalException extends Exception
{
	public  GreenSignalException();
super("you can go ahead exception!");
}

}


	
	 
	
	
