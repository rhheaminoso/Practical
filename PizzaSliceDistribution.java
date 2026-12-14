import java.util.Scanner;

public class PizzaSliceDistribution {
    public static void main(String[]args){
        System.out.println("=== PIZZA DISTRIBUTION REPORT===");
        Scanner input = new Scanner(System.in);
        System.out.print("Pizza Slices:");
        int pizza_slices= input.nextInt();
        System.out.print("People:");
        int people= input.nextInt();

        System.out.println("Remaining Slices:" + (pizza_slices % people));
        input.close();


    }
}
