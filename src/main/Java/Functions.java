public class Functions {


    /** java functions, operators, parameter, argument, function's return type,
 and how to store functions value in a variable. */

    // this is s single line comment.

    // ToDo: make sure everyone understand the above topic

    //public void gradeStudents(){ }//  empty function | function name: gradeStudents |
    // function value will go in () bracket
    //  ()  empty method

//Q:15.Write an if-else statement that prints Pass if score is 70 or higher and Try again otherwise.
    // java operators:  =, +, -, *, /,  (kind 1)
    // logical operator: &&, ||, (AND & OR)
    // Comparison: ==, >, <, >=, <=, !=
    // Learning conditionals in java: if else, else if, statements

    //string return type
public String gradeStudents(int score){

    if(score >=70 &&  score <80) {
        return "grade: D";
       // System.out.println("grade: D");
    }
    else if(score >= 80 && score < 90){
        return "grade: B";
        //System.out.println("grade: B");
    }
    else if(score >=90 && score <100){  // != anything but 100 - not equal to 100
        return "grade: A";
        //System.out.println("grade: A");
    }
    else if(score == 100) {
        return  "grade: A+";
        //System.out.println("grade: A+");
    }
    else if(score > 100) {
        return "Ask your professor to look at your paper again";
      //  System.out.println("Ask your professor to look at your paper again");
    }

    else if(score == 10 || score == 69) {
        return "either way you fail";
        //System.out.println("either way you fail");
    }

    else {
        return "Try again";
        //System.out.println("Try again");

    }

}
}
