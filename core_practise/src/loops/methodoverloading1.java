package loops;

public class methodoverloading1 {
	public static void main(String[]args) {
		birds c=new birds();
		c.animal("abc"); 
		}
	}
class birds
{
	public void animal()
	{
		System.out.println("kingfisher");
	}
public void animal(String s) {
	System.out.println("parrot");
}
}
