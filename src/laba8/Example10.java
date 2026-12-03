package laba8;

import java.io.*;

public class Example10 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(new FileInputStream("C:\\java_ex\\MyFile1.txt"), "cp1251"));
            // PrintWriter удобен тем, что у него есть println()
            PrintWriter out = new PrintWriter("C:\\java_ex\\MyFile5.txt", "cp1251");
            int lineCount = 0;
            String s;
            while ((s = br.readLine()) != null) {
                lineCount++;
                out.println(lineCount + ": " + s);
            }
            br.close();
            out.flush();
            out.close();
            System.out.println("Работа PrintWriter завершена!");
        } catch (IOException e) {
            System.out.println("Ошибка !!!!!!!");
        }
    }
}
