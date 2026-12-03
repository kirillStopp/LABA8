package laba8;
import java.io.*;
public class Example4 {
    public static void main(String[] args) {
        try {
            // Создаю файлы
            File f1 = new File("C:\\java_ex\\numIsh.txt");
            File f2 = new File("C:\\java_ex\\numRez.txt");
            f1.createNewFile();
            f2.createNewFile();

            // Записываю числа как обычный текст (чтобы в блокноте было читаемо)
            PrintWriter pw = new PrintWriter(f1, "UTF-8");
            pw.println(1.5);
            pw.println(2.7);
            pw.println(3.14);
            pw.flush();
            pw.close();
            System.out.println("Числа записаны в первый файл!");

            // Читаю из первого файла и переписываю во второй
            BufferedReader br = new BufferedReader(new FileReader(f1));
            PrintWriter out = new PrintWriter(f2, "UTF-8");
            String line;
            System.out.println("--- Чтение и перезапись ---");
            while ((line = br.readLine()) != null) {
                out.println(line);
                System.out.println("Число: " + line);
            }
            br.close();
            out.flush();
            out.close();
            System.out.println("Копирование завершено!");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}