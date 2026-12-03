package laba8;
import java.io.File; // Импортируем класс для работы с файлами и папками
public class Example1 {
    public static void main(String[] args) {
        try {
            // Создаю файл в папке java_ex
            File f1 = new File("C:\\java_ex\\MyFile1.txt");
            f1.createNewFile();
            // Проверяю, что файл точно создался, и вывожу его путь
            if (f1.exists()) {
                System.out.println("Создан!!!!");
                System.out.println("Полный путь 1: " + f1.getAbsolutePath());
            }
            // Создаю сразу несколько вложенных папок
            File f3 = new File("C:\\java_ex\\Papka1\\Papka2\\Papka3");
            f3.mkdirs();
            System.out.println("Полный путь 3: " + f3.getAbsolutePath());
        } catch (Exception e) {
            // Если что-то пошло не так (например, нет прав на диск), вывожу ошибку
            System.out.println("Ошибка!!! " + e);
        }
    }
}
