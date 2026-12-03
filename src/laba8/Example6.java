package laba8;

import java.io.*;

public class Example6 {
    public static void main(String[] args) {
        try {
            Reader in = new FileReader("C:\\java_ex\\MyFile1.txt");
            // Второй параметр true значит, что я дописываю в конец файла, а не стираю его
            Writer out = new FileWriter("C:\\java_ex\\MyFile2.txt", true);
            int oneByte;
            while ((oneByte = in.read()) != -1) {
                out.append((char) oneByte);
                System.out.print((char) oneByte);
            }
            in.close();
            out.close();
            System.out.println("\nФайл перезаписан посимвольно!");
        } catch (IOException e) {
            System.out.println("Ошибка!!!!");
        }
    }
}
