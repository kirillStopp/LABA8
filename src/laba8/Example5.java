package laba8;
import java.io.*;
import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Создаем файл
            File f1 = new File("C:\\java_ex\\text_utf.txt");
            if (f1.exists()) f1.delete(); // Удаляем старый файл, если он был
            f1.createNewFile();

            // --- ЗАПИСЬ СТРОК С КЛАВИАТУРЫ ---
            // Спрашиваем у пользователя, сколько строк он хочет записать
            System.out.print("Введите количество строк для записи в файл: ");
            int count = sc.nextInt();
            sc.nextLine(); // Очищаем буфер после ввода числа (чтобы следующий nextLine() не пропустил ввод)

            // Открываем поток для записи в UTF-8
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f1), "UTF-8"));

            // Цикл для ввода строк
            for (int i = 0; i < count; i++) {
                System.out.print("Введите строку " + (i + 1) + ": ");
                String line = sc.nextLine(); // Считываем строку с клавиатуры
                bw.write(line);              // Записываем её в файл
                bw.newLine();                // Переход на новую строку в файле
            }

            bw.flush();
            bw.close();
            System.out.println("Данные успешно записаны в файл text_utf.txt!");

            // --- ЧТЕНИЕ СТРОК ИЗ ФАЙЛА ---
            System.out.println("\n--- Чтение из файла ---");
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f1), "UTF-8"));
            String readLine;
            while ((readLine = br.readLine()) != null) {
                System.out.println(readLine);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
