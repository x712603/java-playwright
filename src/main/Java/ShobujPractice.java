import java.util.Scanner;

public class ShobujPractice {
 public static void main(String[] args) {

     Scanner scanner = new Scanner(System.in);

     System.out.print("Enter your name: ");
     String name = scanner.nextLine();

     System.out.println("Enter your age: ");
     int age = scanner.nextInt();

     System.out.print("Hello " + name + ".");
     System.out.println(" You are " + age + " years old.");

     scanner.close();

 }
} //End of Class

