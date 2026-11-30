import java.util.Scanner;

public class volcilindro {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Radio y altura: ");
        double r = s.nextDouble(), h = s.nextDouble();
        System.out.println("Volumen: " + (Math.PI * r * r * h));
    }
}