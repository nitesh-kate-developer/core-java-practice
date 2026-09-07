        package exception_handling_basic;

public class exceptionthrows {

	public static void main(String[] args) {
		
		
			Visa v=new Visa();
			try
			{
				v.apply();
			
			}
			catch(AException | BException ex)
			{
				
			}
		}
	}
			class Visa
			{
				public void apply() throws AException,BException
				{
					int age=19;
					if(age>20)
					{
						throw new AException();
						
					}
					else if(age>20 && age<40)
					{
						throw new BException();
						
					}
				}
			}
				
			
	
			class AException extends Exception
			{
				
			}
		class BException extends Exception
		{
		
		}

	


