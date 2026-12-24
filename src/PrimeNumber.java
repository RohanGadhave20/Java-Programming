/*
 Check whether a number is Prime or Not.
*/
import java.util.*;
public class PrimeNumber {
    public static void main(String[]args)
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter the number you want to check: ");
        int inputNumber = sobj.nextInt();
        int N = inputNumber;
        int i;
        boolean isPrime = true;


        if(N<1)
        {
           isPrime= false;
        }
        else
        {
           for( i=2 ;i<N;i++)
           {
               if(N%i == 0 )
               {
                   isPrime= false;
                   break;

               }


           }
           if(isPrime)
           {
               System.out.println("given number is prime");
           }
           else{
               System.out.println("the given is not the  prime number ");
           }


        }
        sobj.close();



    }
}
