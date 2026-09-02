package exceptionhandling;

public class Runtimeexception {
	public static void main(String[] args)
	{
		int num = 20;
		
		if(num>10)
		{
			throw new RuntimeException();
		}
		
		System.out.println("Good morning");
		
	}

}
