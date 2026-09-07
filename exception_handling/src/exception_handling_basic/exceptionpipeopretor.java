package exception_handling_basic;

public class exceptionpipeopretor {
public static void main (String[]args)
{
	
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
	
	catch(Exception ex)
	{ex.printStackTrace();
}
}
}
class RedSignalException extends Exception
{

}
class YellowException extends Exception
{
	
}
class GreenException extends Exception
{
}	
	
	
	
}