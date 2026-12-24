import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] programs = {"notepad.exe", "calc.exe", "mspaint.exe"};

        for (int i = 0; i < programs.length; i++) {
            System.out.print("имя программы [" + programs[i] + "]: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) name = programs[i];

            try {
                Process p = new ProcessBuilder(name).start();
                System.out.println("PID: " + p.pid());
                System.out.println("процесс работает: " + p.isAlive());
                System.out.println("информация: " + p.info());

                System.out.print("завершить д/н: ");
                if (sc.nextLine().trim().equalsIgnoreCase("д")) {
                    p.destroy();
                    p.waitFor();
                    System.out.println("процесс завершён");
                } else {
                    System.out.println("процесс оставлен работать");
                }
            } catch (IOException e) {
                System.out.println("не удалось запустить " + name);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        sc.close();
    }
}
