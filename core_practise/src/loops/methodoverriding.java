package loops;

public class methodoverriding {
	public static void main(String[]args) {
		Students stud=new Students();//dmd or polymorphic obj.
		stud.child1();
		
		
	}

}
class Students
{
	public void child1()
	{
		System.out.println("child is study");
		
	}
}
class Teacher extends Students
{
	public void child()
	{
		System.out.println("not good in class");
	}
}