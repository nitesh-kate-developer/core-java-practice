package exceptionhandling2;

public class class1 {
public static void main(String[]args)
{
	int age=17;
	try
	{
	if(age<18)
	{
	throw new Exception("age is invaild");	
	}
	else
	{
		System.out.print("voting");
		
	}
	}
	catch(Exception ex)
	{
			ex.printStackTrace();
	}
	System.out.println("gdjkdgdg");
}
	
}
