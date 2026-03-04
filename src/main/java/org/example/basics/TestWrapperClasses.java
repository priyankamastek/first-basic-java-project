// User Story : Accept a numeric value as String and convert it to the number.
package org.example.basics;

public class TestWrapperClasses {

    public static void convertStringToInteger(){
       // Declare variables
        String phoneNumberStr = "98889888854";
        // java.lang Wrapper classes are used as converter
        // int = Integer.parseInt(String)
        //int phoneNumberInt = Integer.parseInt(phoneNumberStr);
        // If application raises any exception at runtime, it will terminate the code
        try {
            long phoneNumberLong = Long.parseLong(phoneNumberStr); // raise the exception and take control to catch
            System.out.println("Phone number - " + phoneNumberLong); // wrong
        }catch(NumberFormatException e){
            System.out.println("The passed string could not be parsed");
        }
        System.out.println("End of the method");
    }

     public static void  addTwoNumbers(){
        int number1 = 10;
        int number2 = 20;
        int totalSumOfValues = number1 + number2;
         System.out.println("Sum of 2 values - " + totalSumOfValues);
     }

     public static void divideTwoNumber(){
        int number1 = 10;
        int number2 = 2;
         // postgres if then .. else  end if;
         // Java Syntax :
        /*   if  (condition is True) {
               ....
           }
           else {
             ...
         }*/
          if (number2 <= 0) {
              System.out.println("Number2 cannot be 0");
         }
          else {
              int divisionResult = number1 / number2;
              System.out.println("Division Result - " + divisionResult);
          }
        // Write the code to divide the 2 numbers
         /*try {
             int divisionResult = number1 / number2;
             System.out.println("Division Result - " + divisionResult);
         }catch(ArithmeticException e){
             System.out.println("Division Error - "+ e.getMessage());
         }*/

         System.out.println("End of the method");
     }

     // Execution starts from main() method
    public static void main(String[] args) {
       // invoke the other method of class
        System.out.println("within the main() method");
        convertStringToInteger();
        System.out.println("Going for next method execution");
        divideTwoNumber();
        System.out.println("main() method completed");

    }
}
