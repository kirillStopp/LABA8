package laba8;

import java.io.*;

public class Example7 {
    public static void main(String[] args) {
        try {
            // BufferedReader читает целыми строками (быстрее)
            BufferedReader br = new BufferedReader(new FileReader("C:\\java_ex\\MyFile1.txt"), 1024);
            BufferedWriter out = new BufferedWriter(new FileWriter("C:\\java_ex\\MyFile3.txt"));
            int lineCount = 0;
            String s;
            while ((s = br.readLine()) != null) {
                lineCount++;
                System.out.println(lineCount + ": " + s);
                out.write(s);
                out.newLine(); // добавляю перенос строки
            }
            br.close();
            out.flush();
            out.close();
            System.out.println("Буферизованное копирование завершено!");
        } catch (IOException e) {
            System.out.println("Ошибка !!!!!!!");
        }
    }
}