import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Блокнот");
        System.out.println("2 - Калькулятор");
        System.out.println("3 - Paint");
        System.out.print("выбери программу: ");
        String choice = sc.nextLine();
        String name;

        if (choice.equals("1")) {
            name = "notepad.exe";
        } else if (choice.equals("2")) {
            name = "calc.exe";
        } else if (choice.equals("3")) {
            name = "mspaint.exe";
        } else {
            System.out.println("нет такого варианта");
            sc.close();
            return;
        }

        Process p = new ProcessBuilder(name).start();
        System.out.println("PID: " + p.pid());
        System.out.println("процесс работает: " + p.isAlive());
        System.out.println("информация: " + p.info());
        System.out.print("завершить д/н: ");
        if (sc.nextLine().equalsIgnoreCase("д")) {
            p.destroy();
            System.out.println("запрошено завершение");
        }
        sc.close();
    }
}
