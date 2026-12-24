import java.util.*;

/*
Given a positive integer N, determine whether it is a Perfect Number.

A Perfect Number is a number whose sum of all its proper divisors (excluding itself) is equal to the original number.
*/
public class PerfectNumber {

    public static void main(String[]args)
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("enter the number you want check : ");
        int N = sobj.nextInt();
        int sum = 0;


        if(N < 0)
        {
            System.out.println("enter the number greater than zero :");
            return;
        }
        else{
            for(int i = 1;i<N;i++)
            {
                if(N%i == 0)
                {
                    sum = sum+i;
                    System.out.println(i);
                }



            }
            if(sum == N)
            {
                System.out.println(N +"is a perfect number ");
            }
            else{
                System.out.println(N +"is a not  perfect number ");

            }

        }






    }









}
