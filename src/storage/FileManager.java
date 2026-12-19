package BHMS_v1.src.storage;

import java.io.File;

public class FileManager {
    public static void plainTextDB() {
        File file = new File("data/BHDB.txt");
        try {
            if(file.createNewFile()) {
                System.out.println("File created.");
            } else {
                System.out.println("existing");
            }
        } catch (Exception e) {
            System.out.println("File dont exist");
        }
    }
}
