import java.util.Scanner;

class Hello {
    public static void main(String[] args) {

      String name;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.println("Hello, " + name + "!");


        sc.close();   // Good practice
    }
}