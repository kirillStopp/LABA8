package laba8;

import java.io.*;

public class Example8 {
    public static void main(String[] args) {
        try {
            InputStream inFile = new FileInputStream("C:\\java_ex\\MyFile1.txt");
            // InputStreamReader превращает байты в символы с нужной кодировкой
            Reader rFile = new InputStreamReader(inFile, "cp1251");
            int oneByte;
            while ((oneByte = rFile.read()) != -1) {
                System.out.print((char) oneByte);
            }
            System.out.println("\nКонец");
            inFile.close();
            rFile.close();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
