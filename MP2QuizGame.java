import java.util.Scanner; //imports the Scanner class to be able to read user input
public class MP2QuizGame {
    public static void main(String[] args) {
        Scanner readLine = new Scanner(System.in); //creates a Scanner object that reads user input
        System.out.println("What is 9 + 10?");
        System.out.println("A: 18    B: 19    C: 20    D: 21");
        String answer1 = readLine.nextLine();
        if (answer1.equals("B") || answer1.equals("b")) {
            System.out.println("Correct");
        }
    }
}