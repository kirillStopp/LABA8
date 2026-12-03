package laba8;
import java.io.*;

public class Task2 {
    public static void main(String[] args) {
        String inputFile = "C:\\java_ex\\input2.txt";
        String outputFile = "C:\\java_ex\\output2.txt";

        // Сначала создаю исходный файл с данными
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(inputFile), "UTF-8"))) {
            bw.write("Первая строка (её мы пропустим)");
            bw.newLine();
            bw.write("Вторая строка (её мы перепишем)");
            bw.newLine();
            bw.write("-1.5 2.5 -3.0 4.4 5.1"); // 5 чисел, среди них есть отрицательные
            bw.newLine();
            System.out.println("Исходный файл input2.txt успешно создан!");
        } catch (IOException e) {
            System.out.println("Ошибка при создании файла: " + e.getMessage());
            return;
        }

        // Теперь читаю исходный файл и записываю отфильтрованные данные
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(inputFile), "UTF-8"));
             BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8"))) {
            String line1 = br.readLine(); // читаю первую строку, но не записываю её
            String line2 = br.readLine(); // вторая строка — её переписываю
            bw.write(line2);
            bw.newLine();
            String numbersLine = br.readLine(); // строка с числами
            String[] numbers = numbersLine.split(" ");
            System.out.println("\n--- Отфильтрованные данные ---");
            System.out.println("Строка: " + line2);
            System.out.print("Положительные числа: ");
            for (String numStr : numbers) {
                double num = Double.parseDouble(numStr);
                if (num > 0) { // оставляю только положительные
                    bw.write(num + " ");
                    System.out.print(num + " ");
                }
            }
            System.out.println();
            System.out.println("\nДанные успешно переписаны в output2.txt!");
        } catch (IOException e) {
            System.out.println("Ошибка при обработке файлов: " + e.getMessage());
        }
    }
}
