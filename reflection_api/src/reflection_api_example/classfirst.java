package reflection_api_example;

import java.lang.reflect.Constructor;

public class classfirst {
	public static void main(String[] args) throws Exception  {
		Class<?>cls=Class.forName("reflection_api_example.Employee");
		
		Constructor<?>[] constructors=cls.getDeclaredConstructors();
		for(int i=0; i<constructors.length;i++)
		{
			System.out.println(constructors[i]);
		}
		
	}

}
class Employee
{
	public Employee()
	{
		
	}
	public Employee(int i,int j)
	{
		
	}
	private Employee(int j)
	{
		
	}
}