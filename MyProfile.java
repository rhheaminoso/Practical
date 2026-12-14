import java.util.Scanner;
public class MyProfile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = input.nextLine();
        System.out.print("Enter your age:");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Enter your course:");
        String course = input.nextLine();
        System.out.print("Enter your section:");
        char section = input.next().charAt(0);
        System.out.print("Enter enrolled: ");
        boolean enrolled = input.nextBoolean();


        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("Section: " + section);
        System.out.println("Enrolled: " + enrolled);
        input.close();
    }
}
