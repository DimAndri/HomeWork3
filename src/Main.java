import java.io.*;
import exceptions.MyWriteException;
import exceptions.MyReadException;



public class Main {
    public static void main(String[] args) throws MyWriteException, MyReadException {

        try {
            runApp();
        }catch (MyWriteException e){
            System.out.println("Ошибка вывода: " + e);
        }catch (MyReadException e){
            System.out.println("Ошибка ввода: " + e);
        }
    }

    private static void runApp() throws MyWriteException, MyReadException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("file.txt", false))){
            writer.write("Привет, Мир!");
            writer.newLine();
            writer.write("Меня зовут Дмитрий!");
            writer.newLine();
            writer.write("Я обязательно стану Java-разработчиком!");
        } catch (IOException e) {
            throw new MyWriteException(e);
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new MyReadException(e);
        }
    }
}