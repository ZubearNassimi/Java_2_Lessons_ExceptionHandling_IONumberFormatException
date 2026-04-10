/**
 * @author Zubear Nassimi
 */
package ExceptionHandling;
import java.util.*;

public class IONumberFormatException 
{
    public static void main(String[] args) 
    {
        try
        {
            Scanner input = new Scanner(System.in);
            int     anInteger;
            
            System.out.print("Enter an integer: ");
            String str = input.next();                  //this is a string
            anInteger  = Integer.valueOf(str);          //grabbing integer value of string
            
            System.out.println("You entered " + anInteger);
        }
        catch (NumberFormatException e)
        {
            System.out.println(e.toString());
            System.out.println("An exception was thrown");
        }
        System.out.println("Last line");
    }
}

/*

ArithmeticException             a / 0
InputMismatchException          input.nextInt()
NumberFormatException           integer.valueOf()

*/
