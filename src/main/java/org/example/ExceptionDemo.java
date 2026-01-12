package org.example;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo {
    public static void show()  {
      FileReader reader = null;
        try {
          reader = new FileReader("file.txt");
          System.out.println("FIle open");
      } catch (FileNotFoundException e) {
          System.out.println(e.getMessage());
      } finally {
            try {
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
