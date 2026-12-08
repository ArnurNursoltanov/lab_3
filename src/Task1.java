import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String text = sc.nextLine().toLowerCase();

        String vowels = "aeiouаеёиоуыэюя";
        int vowelCount = 0;
        int consonantCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!Character.isLetter(c) || c == 'ъ' || c == 'ь') {
                continue;
            }
            if (vowels.indexOf(c) != -1) {
                vowelCount++;
            } else {
                consonantCount++;
            }
        }

        System.out.println("Количество гласных: " + vowelCount);
        System.out.println("Количество согласных: " + consonantCount);
    }
}