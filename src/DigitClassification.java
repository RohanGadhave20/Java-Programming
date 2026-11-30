/* 	Count how many digits of a number are even, odd and zero separately */
import java.util.*;

public class DigitClassification {

    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter the positive number : ");
        int inputNumber = sobj.nextInt();

        int i = inputNumber;
        int countEven = 0;
        int countOdd = 0;
        int countZero = 0;

        if(i<0)
        {
            System.out.println("enter the positive number");
            return ;
        } else if (i == 0) {
            countZero++;


        } else{

            while(i>0)
            {
                int Digit = i % 10;
                i = i/10;
                if(Digit == 0)
                {
                    countZero++;
                }
                else if(Digit % 2 == 0)
                {
                    countEven++ ;

                }
                else
                {
                    countOdd++;

                }




            }




        }
        System.out.println("even digit number is : "+countEven);
        System.out.println("odd digit number is : "+countOdd);
        System.out.println("zero  digit number is : "+countZero);
        sobj.close();

    }
}
