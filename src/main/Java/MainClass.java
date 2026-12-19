import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class MainClass {
    public static void main(String[] args) {

/** DataType variableName = valueOfTheVaRIABLE;
 * RULE-1: Inside a method, constructor, or block
 */
        final int MY_SSN = 123445674;

        String city = "Boston"; //can contain any character.
        int num = 20; //whole number - negative/positive
        double price = 40.1; //it can contain only decimal values
        boolean isSaturday = false; //can contain true
        char initial = 'n';


// Java uses camelCase for variable names : we capitalize first letter of each word
//        String myName; //This is camel case
//        String UPPER_SNAKE_CASE; //This is snake case
//        String name = "Adam";
//        int age2 = 25;
//        double height = 167.1;
//
//        System.out.println("My name is " + name + ". My age is " + age2 + ". My height is " + height); //String literal : ""

        Class2 class2 = new Class2(); //create object/variable of the class2: instance variable
        Class3 class3 = new Class3();
//
        class3.methodFromClass3();
        class3.anotherMethod();
//
        class2.addNumbers(3, 5);
        class2.printNames();
        class2.functionName(); //what's the difference between static and non-static method

        // Conditional
        // java operators:  =, +, -, *, /,  (kind 1) **
        // logical operator: &&, ||, (AND & OR)
        // Comparison: ==, !=, >, <, >=, <=

        // Learning conditionals in java: if, else, else if, statements

        //S1- create a connection between Operator and MainClass.
        //S2- Call the function

        Operators operators = new Operators();  // creating object for Operator class. in side of a MainClass.
        // operators with lower case is also called reference variable
       // operators.ifElsePractice();  //Called the function that reside inside of the Operator class
//          operators.multiplicationFunction(2,8,1);
//          operators.multiplicationFunction(7,3,1);

          operators.multiplicationFunction(1,2,3);
          //System.out.println(operators.multiplicationFunction(2,3,1));
          int product = operators.multiplicationFunction(3,8,2);
          //System.out.println(product);


//Arrays - to store multiple values of the same datatype, (String, int, boolean, customType)
        String[] students = {"Adam", "Amerin", "Rayhan", "Nusret", "Shobuj", "Adam", "Amerin", "Rayhan", "Nusret", "Shobuj"};
        int [] grades ={90,88,91,98,99};

        // loops: for, while, do-while
//        System.out.println(students[0]);
//        System.out.println(students[1]);
//        System.out.println(students[2]);
//        System.out.println(students[3]);
//        System.out.println(students[4]);
//        System.out.println(students[5]);

        // i++: increment i by 1, Future: i by 2, i by 5
        // i+=number: i increases by 2 or any other number
        int sizeOfStudentArray = students.length;
        //System.out.println("Length of Students array: "+sizeOfStudentArray);

        for (int i=0; i < sizeOfStudentArray; i++) {
            //System.out.println("Student no: " + (i+1) + " is " + students[i]);

 //            System.out.println(students[i] + " scored: " + grades[i]);
             //System.out.println("print i's value: " + i);
            //System.out.println("print i's value: " + i + " square of i is: " + i*i);
        }


       // operators.divideFunction(10, 2);
      //  operators.divideFunction(20, 2);

//        int divisionResult =operators.divideFunction(50,2);
//        System.out.println((operators.divideFunction(100,50)));
       // System.out.println(divisionResult);


//        Functions functions = new Functions(); //creating object for Functions class. class name is Functions
//        // The word 'functions' is called reference variable
//
//        String grade1 = functions.gradeStudents(90);   // A string value
//        System.out.println(grade1);
//
//
//        String grade3 = functions.gradeStudents(80);
//
//        functions.gradeStudents(90);
//        functions.gradeStudents(80);
//        functions.gradeStudents(75);
//        functions.gradeStudents(10);
//        functions.gradeStudents(69);
//        functions.gradeStudents(200);
//
//        System.out.println(functions.gradeStudents(90));
//        System.out.println(functions.gradeStudents(80));
//        System.out.println(functions.gradeStudents(25));


        //inputNumber % 2 ==0
        int anum=4/1; //returns quotient 2-restul of the calculation
        int num2 = 4 % 3; //0-remainder.

        //if a number is divisible by 2 == it is an even number
        //if a number is not divisible by 2 == it is an odd number

            //10,11,13,49
                    // reverser a number

        //System.out.println("Print the result: " + num2);

// Vehicle example //

// created a object for the vehicle. Pass by reference.
        //Functions functions = new Functions();
        //

//This is a vehicle object we created
        Vehicle vehicle = new Vehicle("Honda", "Red", "Civic", 2021);
vehicle.introduceYourVehicle();


Vehicle vehicle2 = new Vehicle("Honda", "Blue", "Pilot");


//        }
//
////Q.16.	How many ways can you assign arguments for a method? Tip: pass by value /reference
//public void passArgumentByValue(String name){
//
//}
//public void passArgumentByReference(int aNumber){
//
//}

// Why don't we make all the method Static?

// 11/1/26 - New Notes

        ElectricVehicle electricVehicle = new ElectricVehicle("Battery",
                "4sto60",false, new String[]{"wheel", "headlight", "abc"});



        //    int j=0;
//    while (j<10){
//        System.out.println("J's value is: " + j);
//        j++;
//
//    }>

//    Find the largest number in int[] nums = {4, 17, 9, 23, 6}; with a for-each loop.
      //  int[] nums ={4, 17, 9, 23, 6}

        //39, 90
        int num11 = 39;
        int num22 = 90;
        //Can you find the biggest number from the given data?

        if(num11 > num22){
            System.out.println("The num11 is the biggest");
        } else System.out.println("The num22 is the biggest");

        int[] numbers ={90,30};
        if(numbers[0]> numbers[1]){
            System.out.println(" The first number is the biggest");
        }else System.out.println(" The second number is the biggest");


//Use a while loop to find how many times you can cut in half 1,000 before it drops below 1.

//   1000/2=500/2/250
   int givenNumber = 1000;
   int counter =0;
   while (givenNumber > 0){
       givenNumber = givenNumber /2;
       counter++;
   }
   System.out.println("The number of times the given number can be cut in half is "+ counter);


//  List and hasMap
        //single variable-
        // Array - lets you store multiple value of the same type
        //multiple value of different type.
        //ArrayList -

        //creating an object of ArrayList Class
List<Integer> list = new ArrayList<Integer>();
//add, update, remove, get
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("The elements in my list are: "+list); //[10, 20, 30, 40]

        System.out.println("get 1 returns: "+list.get(1));
        list.remove(3);

//HashMap
        //Create a HashMap object
        HashMap<String, String> headers = new HashMap<>();

        headers.put("Content-Type", "application/json");
        headers.put("secret", "abc123");
        headers.put("userName", "json123");
        headers.put("Password", "2342");



        //1.Convert a String to Uppercase and Lowercase

        String word = "Playwright";
        word.toUpperCase();
        System.out.println("Uppercase: " +word.toUpperCase());
        System.out.println("Lowercase: " +word.toLowerCase());

//        word.toLowerCase();
//        System.out.println("lowercase: " +word);

        //2.Count the Number of Characters in String

        System.out.println("The length of the word: "+word.length());

        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
        int count=0;
     //3.Count the Occurrences of a Characters -  how many times a letter appears in a word

   //target = p
        for (int i = 0; i < word.length(); i++) {
            if  (word.charAt(i)== 'P'){
                count++;
            }

        }
        System.out.println("how many times P appeared: " +count);

 //HashMap
        String word2 = "Banana";
    //target letter  = n


        HashMap<Character, Integer> map = new HashMap<>(); //Key-value

        for (int i = 0; i < word2.length(); i++) {
            char eachLetter = word2.charAt(i);

//how to negate true statement to false?
            if (!map.containsKey(eachLetter)) {
            //    map.put('b', 3);
                map.put(eachLetter, 1);

            }else {
                int value = map.get(eachLetter);
                value++;
                map.put(eachLetter, 1);

            }
        }

        System.out.println("The map values are: " + map);



    }    //Main class ends here



    //Week2.2, Q-12 Write a method named isEven that accepts an int parameter and
// returns true if the number is even; otherwise, it returns false.

    public static boolean isEven(int inputNumber){
        if(inputNumber % 2 ==0){
            return true;
        }else
            return false;
    }

}