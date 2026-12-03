package laba8;

import java.io.*;
import java.util.Arrays;

public class Example3 {
    public static void main(String[] args) {
        try {
            InputStream inFile = new FileInputStream("C:\\java_ex\\MyFile1.txt");
            byte[] buff = new byte[5]; // буфер на 5 байт
            int count;
            // Читаю сразу по 5 байт
            while ((count = inFile.read(buff)) != -1) {
                System.out.println("количество = " + count + ", buff = " + Arrays.toString(buff)
                        + ", str = " + new String(buff, 0, count, "cp1251"));
            }
            inFile.close();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
