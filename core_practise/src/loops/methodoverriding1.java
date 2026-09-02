package loops;

public class methodoverriding1 {
public static void main(String[]args){
College col = new Principle();
col.child();
}
}
class College
{
	public void child()
	{
		System.out.println("child is study ");
	}
}
class Principle extends College
{
	public void child()
	{
		System.out.println("not good in class");
}
}