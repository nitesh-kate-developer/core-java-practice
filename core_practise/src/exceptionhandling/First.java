package exceptionhandling;

public class First {

	public static void main(String[] args)
	{
int salary=15000;
try
{
if(salary>=20000)
{
	System.out.println("salary is eligible for loan");
}
else
{
	throw new Exception(" no loan");
}

	}
catch(Exception ex)
{
	ex.printStackTrace();
}
System.out.println("improve your credit score");
}
}
