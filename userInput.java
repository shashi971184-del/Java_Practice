import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("please enter your name: ");
    String name = input.nextLine();
    System.out.println("good morning " + name + " jii");
    }
}
