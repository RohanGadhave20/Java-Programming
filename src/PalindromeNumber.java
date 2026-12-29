import java .util.*;
public class PalindromeNumber {
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter the positive number : ");
        int b = sobj.nextInt();
        int reverse =0;

        if(b<1)
        {
            System.out.println("enter the positive number  ");
            return;
        }
        else{
           int  i = b;
            while(i!=0)
            {
                int Digit = i%10;

                reverse= reverse*10+Digit;
                i = i/10;

            }

        }
        if(reverse == b)
        {
            System.out.println("the given number is palindrome ");
        }else {
            System.out.println("The given number is not palindrome");
        }
    }
}
