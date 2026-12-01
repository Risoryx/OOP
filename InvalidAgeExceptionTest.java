// Program to create a user defined exception "InvalidAgeException" that takes age as a COMMAND LINE ARGUMENT and raises the exception if age<18
class InvalidAgeException extends Exception{                              // Since the exception is a subclass of Exception class, it will be a checked exception.               
    InvalidAgeException(String message){
        super(message);
    }
}


public class InvalidAgeExceptionTest {                                   // We don't have to add throws here since we are doing try catch
        public static void main(String args[]){
        try{
        int age=Integer.parseInt(args[0]);
        if (age<18){
            throw new InvalidAgeException("Too Young!!!!");    // Don't forget to add new here since we need to make Exception object

        }
        else{
            System.out.println("All good!");
        }
    }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());

}}}
