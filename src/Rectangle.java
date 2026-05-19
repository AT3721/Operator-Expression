import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        float height;
        float width;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter width: ");
        width = scanner.nextFloat();

        System.out.println("Enter height: ");
        height = scanner.nextFloat();

        float dt = width * height;

        System.out.println("Diện tích: " + dt);

    }
}
