/*  Declare three variables:
- Your age
- Your college name
- Your percentage
Print all three. */

public class program1 {
    byte studentAge = 12; // instancce variable
    static int marks = 100;  // static variable
    public static void main(String[] args)
    {

        String collegeName = "Keystone School Of Engineering"; // local variable
        double studentPercentage = 80.23;

        program1 sobj = new program1();


        System.out.println(sobj.studentAge);
        System.out.println(collegeName);
        System.out.println(studentPercentage);

        System.out.println(program1.marks);
    }





}
