
import java.util.Scanner;

/* Given an integer, find its second-largest distinct digit without converting it into a String. */
public class SecondLargestDigit {

    public static void main(String[]args)

    {
        Scanner sobj = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int inputNumber = sobj.nextInt();

        int i = inputNumber;

        int largestNumber = -1;
        int secondLargestNumber = -1;

        if (inputNumber <= 0) {

            System.out.println("Enter a positive integer.");

        } else {

            while (i > 0) {

                int digit = i % 10;
                i = i / 10;

                if (digit > largestNumber) {

                    secondLargestNumber = largestNumber;
                    largestNumber = digit;

                } else if (digit < largestNumber &&
                        digit > secondLargestNumber) {

                    secondLargestNumber = digit;
                }
            }

            if (secondLargestNumber == -1) {

                System.out.println("Second-largest distinct digit does not exist.");

            } else {

                System.out.println("Largest digit: " + largestNumber);
                System.out.println("Second-largest distinct digit: " + secondLargestNumber);
            }
        }

        sobj.close();
        }
    }

