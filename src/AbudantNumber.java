import java.util.*;
public class AbudantNumber {

    public static void main(String[]args)
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("enter the number you want to check: ");
        int inputNumber = sobj.nextInt();
        int i = 1;

        int sum = 0;

        while(i < inputNumber)
        {
            if(inputNumber%i == 0 )
            {
                sum = sum + i;
                System.out.println(i);

            }
            i++;


        }
        if(sum > inputNumber)
        {
            System.out.println(inputNumber+"is a Abudant Number");
        }
        else{
            System.out.println(inputNumber+"is a Abudant Number");

        }

        sobj.close();
    }


}
