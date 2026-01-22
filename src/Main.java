import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        File src = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\src");
        File res = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\res");
        File savegames = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\savegames");
        File temp = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\temp");
        File main = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\src\\main");
        File test = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\src\\test");
        File mj = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\src\\main\\Main.java");
        File uj = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\src\\main\\Utils.java");
        File drawables = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\res\\drawables");
        File vectors = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\res\\vectors");
        File icons = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\res\\icons");
        File tt = new File("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\temp\\temp.txt");


        createFolder(src);
        createFolder(res);
        createFolder(savegames);
        createFolder(temp);
        createFolder(main);
        createFolder(test);

        createFile(mj);
        createFile(uj);

        createFolder(drawables);
        createFolder(vectors);
        createFolder(icons);
        createFile(tt);

        String s = sb.toString();

        try(FileWriter fw = new FileWriter("C:\\Users\\yuliy\\OneDrive\\Рабочий стол\\Games\\temp\\temp.txt")) {
            fw.write(s);
        }catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println(s);
    }

    // метод для создания каталогов
    private static void createFolder(File file) {
        if (!file.exists()) {
            if (file.mkdir()) {
                sb.append(file.getName() + " - " + "The catalog was created successfully!" + "\n");
            } else {
                sb.append(file.getName() + " - " + "Couldn't create a folder!" + "\n");
            }
        } else {
            sb.append(file.getName() + " - " + "The catalog has already been created!" + "\n");
        }
    }

    //метод для создания файлов
    private static void createFile(File file) {
        try {
            if (!file.exists()) {
                if (file.createNewFile()) {
                    sb.append(file.getName() + " - " + "The file was created successfully!" + "\n");
                } else {
                    sb.append(file.getName() + " - " + "Failed to create a file!" + "\n");
                }
            } else {
                sb.append(file.getName() + " - " + "The file has already been created!" + "\n");
            }
        } catch(IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
