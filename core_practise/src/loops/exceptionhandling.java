package loops;

public class exceptionhandling {
	public static void main(String[]args) {
		int money=1000;//90000
		try
		{
			if(money<=90000)
			{
				throw new Exception("paisa kam hai");
			}
			else
			{
				System.out.println("welcome to I phone family");
			}
		}
			catch(Exception ex)
			{
				ex.printStackTrace();
			}
			System.out.println("what a wonderful day");
				
			
		}
	}

