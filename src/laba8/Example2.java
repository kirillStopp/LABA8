package laba8;

import java.io.*;

public class Example2 {
    public static void main(String[] args) {
        try {
            // Открываю файл для чтения
            InputStream inFile = new FileInputStream("C:\\java_ex\\MyFile1.txt");
            int oneByte;
            // Читаю по одному байту, пока не дойду до конца файла
            while ((oneByte = inFile.read()) != -1) {
                System.out.print((char) oneByte); // превращаю байт в символ и вывожу
            }
            System.out.println("\nend");
            inFile.close(); // закрываю поток
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
