import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] defaults = {"notepad.exe", "calc.exe", "mspaint.exe"};

        for (String defaultName : defaults) {
            System.out.print("имя программы [" + defaultName + "]: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) name = defaultName;
            try {
                Process process = new ProcessBuilder(name).start();
                System.out.println("PID: " + process.pid());
                System.out.println("процесс работает: " + process.isAlive());
                System.out.println("информация: " + process.info());
                System.out.print("завершить д/н: ");
                if (sc.nextLine().trim().equalsIgnoreCase("д")) {
                    process.destroy();
                    System.out.println("отправлен запрос на завершение");
                }
            } catch (IOException e) {
                System.out.println("не удалось запустить " + name);
            }
        }
    }
}
