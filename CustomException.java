import java.util.Scanner;

class UnderageException extends Exception {
    public UnderageException(String message) {
        super(message);
    }
}

class AgeValidator {
    public void validateAge(int age) throws UnderageException {
        if (age < 18) {
            throw new UnderageException("Age must be above 18");
        }
    }
}

public class CustomException {
    public static void main(String[] args) {
        AgeValidator a = new AgeValidator();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter age :");
        int age = input.nextInt();
        try {
            a.validateAge(age);
        } catch (UnderageException u) {
            System.out.println("Exception age");
        }
    }
}
