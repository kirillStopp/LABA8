package laba8;
import java.io.*;
public class Example9 {
    public static void main(String[] args) {
        try {
            // Открываем файл, конвертируем байты в символы (указываем UTF-8) и добавляем буфер
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream("C:\\java_ex\\MyFile1.txt"), "UTF-8"
                    )
            );
            // Аналогично для записи: FileOutputStream -> OutputStreamWriter (UTF-8) -> BufferedWriter
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(
                            new FileOutputStream("C:\\java_ex\\MyFile4.txt"), "UTF-8"
                    )
            );
            int lineCount = 0; // Счетчик строк
            String s; // Переменная для хранения прочитанной строки

            System.out.println("--- Начало копирования ---");
            // Читаем файл построчно, пока не дойдем до конца
            while ((s = br.readLine()) != null) {
                lineCount++;

                // Выводим в консоль с номером строки
                System.out.println(lineCount + ": " + s);

                // Записываем строку в новый файл, добавляя перед ней её номер
                bw.write(lineCount + ": " + s);

                // Переходим на новую строку в новом файле
                bw.newLine();
            }
            br.close(); // Закрываем чтение
            bw.flush(); // Принудительно сбрасываем все данные из буфера на диск
            bw.close(); // Закрываем запись
            System.out.println("Копирование с буферизацией и кодировкой завершено!");

        } catch (IOException e) {
            System.out.println("Ошибка!!!!!!");
        }
    }
}
