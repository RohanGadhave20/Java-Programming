import java.util.*;

public class ArmstrongNumber {
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter the number : ");
        int inputNumber = sobj.nextInt();

        int i = inputNumber;
        int count = 0;
        int Digit=0;
        int sum = 0;

        if(inputNumber<0)
        {
            System.out.println("enter the positive number");
        }
        else{
            while(i!=0)
            {
                count++;
                i = i/10;
            }
            if(inputNumber == 0){
                count=1;
            }
            i = inputNumber;
            while (i!=0){

                 Digit = i %10;
                 int power = 1;
                 for(int j=1;j<=count;j++)
                 {
                     power = power * Digit;
                 }
                 sum = sum + power;
                 i=i/10;

            }
            if(sum == inputNumber)
            {
                System.out.println("the given number is armstrong");
            }
            else {
                System.out.println("the given number is not  armstrong");
            }

        }
    }
}