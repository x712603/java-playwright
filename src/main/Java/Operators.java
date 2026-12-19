public class Operators {

    // java operators:  =, +, -, *, /,  (kind 1), %(modulus)
    // logical operator: &&, ||, (AND & OR)
    // Comparison: ==, >, <, >=, <=,
    // Learning conditionals in java: if else, else if, statements
//if a number is divisible by 2 == it is an even number
    //if a number is not divisible by 2 == it is an odd number


    public void ifElsePractice(){

        int age = 25;  // re-initializing: giving a different value
        if(age >= 18) {  //resolves to true/false
            System.out.println("You are an adult");
        }
        else {
            System.out.println("You are not an adult");
        }
String myCountryName;
        myCountryName = "USA";
        if(myCountryName == "USA"){  //resolves to false
            System.out.println("My country name is " + myCountryName);

        }


    }
    public int multiplicationFunction(int number1,
                                      int number2,
                                      int number3 ){  //providing parameter to
        // give values to given variables
        int result;
        return number1 * number2 * number3;



    // System.out.println(number1 * number2 * number3);

    }

//    public int divideFunction(int n1, int num2){    //providing parameter to give values to given variables
//        int result;
//
//        result = n1/num2;
//        return result;
//
//        System.out.println(result);
//    }

}
