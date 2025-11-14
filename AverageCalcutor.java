
import java.util.Scanner;

public class AverageCalcutor {
    public static void main(String[] args) {

        // Kulengeza scanner yolandira zolowera kuchokera kwa wogwiritsa ntchito
        Scanner input = new Scanner(System.in);

        // Kufotokozera kuti wogwiritsa ntchito alembe manambala anayi
        System.out.println("Lowetsani manambala anayi kuti tipeze average:");

        // Kulandira manambala anayi kuchokera kwa wogwiritsa ntchito
        System.out.print("Lembani nambala yoyamba: ");
        double num1 = input.nextDouble();

        System.out.print("Lembani nambala yachiwiri: ");
        double num2 = input.nextDouble();

        System.out.print("Lembani nambala yachitatu: ");
        double num3 = input.nextDouble();

        System.out.print("Lembani nambala yachinayi: ");
        double num4 = input.nextDouble();

        // Kuwerengera average
        double average = (num1 + num2 + num3 + num4) / 4;

        // Kuwonetsa zotsatira
        System.out.println("Average ya manambala omwe mwalemba ndi: " + average);

        // Kutseka scanner
        input.close();
    }
}