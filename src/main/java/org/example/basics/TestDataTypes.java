/**
 * User Story - Print the maximum and minimum values of each data types
 * What data types are supported in Java
 * numbers - whole number, decimal (Primitive data types - single value)
 *  byte(1 byte = 8 bits)
 *  short(2 bytes = 16 bits), int (4 bytes - 32 bits), long(8 bytes  - 64 bits)
 *  float (4 bytes - 32 bits), double (8 bytes - 64 bits)
 *  characters - single character, multiple characters
 *  Single character - char (2 bytes - 16 bits) -Unicode characters - ''
 *  Multi characters - String - ""
 * boolean - true or false (1 bit) - 0 or 1
 */
package org.example.basics;

// Java does not support GLOBAL VARIABLES

import java.sql.SQLOutput;

public class TestDataTypes {
      // variable inside the class

    public static void main(String[] args) {
      // Declare the variables
        // Inside a method, a variable should be initialized with a value
        byte age = 89;
        short smallNumber1 = 6198;
        int valueInt = 767676864;
        long valueLong = 345345489987897855L; // compiler thinks as int value
        float valueFloat = 76888.75884F; // compiler thinks as double value
        double valueDouble = 8787878.56565;
        char valueChar = 'A';
        String valueString = "John Mathew"; // String is a class in Java
        boolean isValueBool = false;
        // int x = 787.5656; // Java does not support round-off the decimals

        System.out.println("byte value - " + age);
        System.out.println("Short value - " + smallNumber1);
        System.out.println("Integer value - " + valueInt);
        System.out.println("Long value - " + valueLong);
        System.out.println("Float value - " + valueFloat);
        System.out.println("Boolean value -" + isValueBool);
        System.out.println("String value - " + valueString.toUpperCase());

        // to find the minimum and maximum value for each data type
       // java.lang Wrapper classes around data types - int data type -> Integer, float -> Float, char -> Character, double -> Double
       // Wrapper classes - Give method to convert from one date type to another data type
       // Wrapper classes - variables MIN_VALUE, SIZE, MAX_VALUE
        System.out.println("INTEGER DATA TYPE");
        System.out.println(Integer.MIN_VALUE + " - " +  Integer.MAX_VALUE + " - " + Integer.SIZE);
        System.out.println("FLOAT DATA TYPE");
        System.out.println("Float min value - " + Float.MIN_VALUE);
        System.out.println("Float min value - " + Float.MAX_VALUE);
        System.out.println("Float min value - " + Float.SIZE);
    }

    public static void checkAge(){
        // Every method in a class will have its own set of variables
        // variable declared inside the methods called as LOCAL VARIABLES
        byte age  = 15;
        System.out.println("Age = " + age);

    }
}
