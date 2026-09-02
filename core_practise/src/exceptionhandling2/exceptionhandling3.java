 package exceptionhandling2;

public class exceptionhandling3 {
	public static void main (String[]args) {
		String password ="ABC@123";
		String password2="XYZ@123";
				try
		{
					if(password.equals(password2))
							{
						System.out.print("login sucessful.");
							}
					else
					{
						throw new Exception("invaild password");
					}
		}
					catch(Exception ex)
					{
						ex.printStackTrace();
					}
				System.out.println("next time better luck");
		}
	
						
	}


