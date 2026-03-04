/**
 * User Story : Sum of the numbers passed to a method.
 */
package org.example.basics;

public class TestMethods {

    // Java supports copy-by values
    public static float sumOfGivenNumbers(int num1, int num2, float num3){
      // Local Variables in method
      float sumOfVaues = num1 + num2 + num3;
      // System.out.println is support only in console-based applications
      //System.out.println("Sum  of 3 values - " + sumOfVaues);
        return sumOfVaues; // 108.56
    }

    public static String sumOfGivenStrings(String str1, String str2)
    {
        // + - can be used to add 2 strings
        // String concatStrings = str1 + str2;
        //return concatStrings;
        return str1 + "    " + str2;
    }

   public static void main(String[] args) {
      /*float result  = 0.0f;

       result = sumOfGivenNumbers(10, 20, 78.56F);
       System.out.println("Sum  of 3 values - " + result);

       result = sumOfGivenNumbers(45, 78, 45.90f);
       System.out.println("Sum  of 3 values - " + result);*/

     String result = null;

     result = sumOfGivenStrings("Hello", "World");
     System.out.println("String concatenation - " + result);

     result = sumOfGivenStrings("Hello", "100");
     System.out.println("String concatenation - " + result);

     result = sumOfGivenStrings("100", "World");
     System.out.println("String concatenation - " + result);

     result = sumOfGivenStrings("Hello", null);
     System.out.println("String concatenation - " + result);

       result = sumOfGivenStrings("10", "20");
       System.out.println("String concatenation - " + result);


    }
}
