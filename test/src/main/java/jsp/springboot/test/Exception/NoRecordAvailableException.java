package jsp.springboot.test.Exception;

public class NoRecordAvailableException extends RuntimeException 
{
	public NoRecordAvailableException(String message)
	{
		super(message);
	}
}
