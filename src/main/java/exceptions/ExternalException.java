package exceptions;

public class ExternalException extends Exception {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2L;
	private int code;
	public ExternalException() {};
	
	public ExternalException(int code, String message) {
		super(message);
		this.code = code;
	}
	public ExternalException(String message) {
		super(message);
	}
	
	public ExternalException(Throwable cause) {
		super(cause);
	}
	
	public ExternalException(String message, Throwable cause) {
		super(message, cause);
	}
	
	public int getCode() {
		return code;
	}
}
