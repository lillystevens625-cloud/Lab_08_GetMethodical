import java.util.Scanner;

public class GetUserName
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Get User Name Program ===");

        // Use SafeInput to get the first name
        String firstName = SafeInput.getNonZeroLenString(in, "Enter your first name");

        // Use SafeInput to get the last name
        String lastName = SafeInput.getNonZeroLenString(in, "Enter your last name");

        // Display full name
        System.out.println("\nYour full name is: " + firstName + " " + lastName);

        in.close();
    }
}
