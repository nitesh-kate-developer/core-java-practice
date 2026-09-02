package loops;

public class methodoverloading {
public static void main(String[]args) {
	cricket m= new cricket();
	m.player(67);
}
}
class cricket
{
	public void player()
	{
		System.out.println("indiateam");
	}
public void player(int i)
{
System.out.println("viratkohli");
}
}