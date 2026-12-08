import java.util.Scanner;

public class Task2 {
    static final String EN = "abcdefghijklmnopqrstuvwxyz";
    static final String RU = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";

    static char shiftChar(char c, int shift) {
        boolean upper = Character.isUpperCase(c);
        char lower = Character.toLowerCase(c);
        String alphabet;
        if (EN.indexOf(lower) != -1) {
            alphabet = EN;
        } else if (RU.indexOf(lower) != -1) {
            alphabet = RU;
        } else {
            return c;
        }
        int n = alphabet.length();
        int index = alphabet.indexOf(lower);
        int newIndex = ((index + shift) % n + n) % n;
        char result = alphabet.charAt(newIndex);
        return upper ? Character.toUpperCase(result) : result;
    }

    static String encrypt(String text, int shift) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append(shiftChar(text.charAt(i), shift));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String text = sc.nextLine();

        System.out.print("Введите сдвиг: ");
        while (!sc.hasNextInt()) {
            System.out.print("Ошибка: введите целое число. Введите сдвиг: ");
            sc.next();
        }
        int shift = sc.nextInt();

        String encrypted = encrypt(text, shift);
        System.out.println("Зашифрованная строка: " + encrypted);
        System.out.println("Проверка (расшифровка): " + encrypt(encrypted, -shift));
    }
}