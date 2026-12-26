import java.util.Scanner;
import java.util.Random;

public class Main {

private int randomNumber;  
private int attempts;  

Main() {  
    Random random = new Random();  
    randomNumber = random.nextInt(100) + 1;  
    attempts = 0;  
}  

public void playGame() {  

    Scanner sc = new Scanner(System.in);  
    int guess;  

    System.out.println("===== NUMBER GUESSING GAME =====");  
    System.out.println();  
    System.out.println("I have selected a number between 1 and 100.");  
    System.out.println();  

    while (true) {  

        guess = sc.nextInt();  
        attempts++;  

        if (guess < randomNumber) {  
            System.out.println("Too Low! Try Again.");  
        }  
        else if (guess > randomNumber) {  
            System.out.println("Too High! Try Again.");  
        }  
        else {  
            System.out.println("Congratulations! You Won!");  
            System.out.println();  
            System.out.println("Correct Number: " + randomNumber);  
            System.out.println("Total Attempts: " + attempts);  
            break;  
        }  
    }  

    sc.close();  
}  

public static void main(String[] args) {  

    Main game = new Main();  
    game.playGame();  
}

}
