package laba8;

import java.io.*;

public class Task3 {
    public static void main(String[] args) {
        String inputFile = "C:\\java_ex\\poem.txt";
        String outputFile = "C:\\java_ex\\consonants.txt";

        // Создаю файл со стихотворением Лермонтова «Парус»
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(inputFile), "UTF-8"))) {
            bw.write("Белеет парус одинокой");
            bw.newLine();
            bw.write("В тумане моря голубом!..");
            bw.newLine();
            bw.write("Что ищет он в стране далекой?");
            bw.newLine();
            bw.write("Что кинул он в краю родном?..");
            System.out.println("Исходный файл poem.txt успешно создан!");
        } catch (IOException e) {
            System.out.println("Ошибка при создании файла: " + e.getMessage());
            return;
        }

        // Строка со всеми согласными буквами (большими и маленькими)
        String consonants = "бвгджзйклмнпрстфхцчшщБВГДЖЗЙКЛМНПРСТФХЦЧШЩ";

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(inputFile), "UTF-8"));
             BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8"))) {
            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                // Разбиваю строку на слова, учитывая пробелы и знаки препинания
                String[] words = line.split("[\\s,.;:!?—\\-]+");
                int count = 0;
                StringBuilder resultLine = new StringBuilder();
                for (String word : words) {
                    if (!word.isEmpty()) {
                        char firstChar = word.charAt(0); // беру первую букву слова
                        // Если первая буква есть в строке согласных — слово подходит
                        if (consonants.indexOf(firstChar) != -1) {
                            resultLine.append(word).append(" ");
                            count++;
                        }
                    }
                }
                if (count > 0) {
                    String outputStr = "Строка " + lineNumber + " (найдено " + count + "): " + resultLine.toString().trim();
                    System.out.println(outputStr);
                    bw.write(outputStr);
                    bw.newLine();
                }
                lineNumber++;
            }
            System.out.println("\nОбработка завершена! Результат в файле consonants.txt");
        } catch (IOException e) {
            System.out.println("Ошибка при обработке: " + e.getMessage());
        }
    }
}