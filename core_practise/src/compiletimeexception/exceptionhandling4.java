package compiletimeexception;

public class exceptionhandling4 {
	public static void main(String []args)
	{
		try
		{
			int num=10;
			if(num>5)
			{
				throw  new Exception();
				
			}
		   
		
	   }
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		System.out.println("Good morning");

}
}
