import java.util.*;

public class sepra_9
{
 
public class ArrayProblems {
 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0, num;
 
        while (true) {
            System.out.print("Enter number (0 to stop): ");
            num = in.nextInt();
            if (num == 0) break;
            sum += num;
        }
 
        System.out.println("Sum = " + sum);
    }
}
}