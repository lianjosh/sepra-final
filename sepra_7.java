
import java.util.*;
public class sepra_7
{
 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {-5, 3, -2, 8, -9};
 
        for (int i = 0; i < arr.length; i++)
            if (arr[i] < 0)
                arr[i] = -arr[i];
 
        System.out.println(Arrays.toString(arr));
    }
}

 

