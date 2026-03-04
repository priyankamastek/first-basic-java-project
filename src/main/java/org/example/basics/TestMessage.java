package org.example.basics; // package should be first statement
// By Default, every java class or code will have access to classes of java.lang
// A Java class may or may not have - main()
// if main() exists - then this class is executable
// access specifier - default, public, private, protected
// sub access specifies static or abstract or final
// public function within class are called as methods
// Jira ticket -> User stories -> Java Development
// User story - Display a "hello" message to the user on the console.
// Ctrl + s - save the code + compiles the java code

public class TestMessage {
    // create or replace function(params) Return integer begin .. end
    public static void main(String[] args) {
       // set of instructions
        // System class - in - Inputs to be entered , out - display on console
       // Java APIs - java.lang.System.out
        System.out.println("Hello World from Java...");
        // sout
        System.out.println("How are you today?");
        System.out.print("Happy Learning!");
    }

}
