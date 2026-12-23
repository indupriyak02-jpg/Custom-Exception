package InsufficientBalanceException;
class InvalidAgeException extends RuntimeException{
	InvalidAgeException(String message){
		super(message);
	}
}
public class Demo2 {
	static void checkAge(int age) {
		if(age<18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("register is completed");
	}
	public static void main(String[] args) {
		try {
			checkAge(16);
		}
		catch(InvalidAgeException e) {
			System.err.println(e.toString());
		}
	}

}
