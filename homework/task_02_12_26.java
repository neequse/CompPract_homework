// https://github.com/dmvdavydov/CompPract_1bach/issues/12
// в репу почему-то как бы сильно я не пытался не добавляется пустая папка tmp

import java.io.IOException;
import java.nio.file.*;

public class task_02_12_26 {
        void main() {
        Path notes = Paths.get("Lesson 13", "notes.txt");
        Path info = Paths.get("Lesson 13", "info.log");
        Path temp = Paths.get("Lesson 13", "temp.dat");
        Path tmp = Paths.get("Lesson 13", "tmp");
        Path backup = Paths.get("Lesson 13", "backup");
        
        try {
            if (!Files.exists(tmp)) Files.createDirectories(tmp);
            if (!Files.exists(backup)) Files.createDirectories(backup);
            if (!Files.exists(notes)) Files.createFile(notes);
            if (!Files.exists(info)) Files.createFile(info);
            if (!Files.exists(temp)) Files.createFile(temp);
            
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get("Lesson 13"))) {
                     
                for (Path file : stream) {
                    if (getExtension(file).equals("txt")) Files.copy(file, backup.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                    if (getExtension(file).equals("log")) Files.move(file, backup.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                    if (getExtension(file).equals("dat")) Files.delete(file);
                }
            }
           
            
            System.out.println("Содержимое папки tmp:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(tmp)) {
                for (Path file : stream) {
                    System.out.println(file.getFileName());
                }
            }
            
            System.out.println("\nСодержимое папки backup:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(backup)) {
                for (Path file : stream) {
                    System.out.println(file.getFileName());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Произошла ошибка при работе c файлами: " + e.getMessage());
        }
    }
    
    
    public static String getExtension(Path path) {
        String fileName = path.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1);
        }
        return "";
    }
}
