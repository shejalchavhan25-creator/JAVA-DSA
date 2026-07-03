import java.util.Scanner;
public class demo{
public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    int x;
    System.out.println("Enter a number: ");
    x = sc.nextInt();
    System.out.println("You entered: " + x);
    sc.close();
}
}