/*
* File: ContentWriter.java
* Author: Kövesdi Ákos
* Copyright: 2025, Kövesdi Ákos
* Group: Szoft IIN
* Date: 2025-10-27
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
import java.io.FileWriter;
import java.io.IOException;

public class ContentWriter implements Writable{

    @Override
    public void writeContent(String content) {
        try {
            tryWriteContent(content);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void tryWriteContent(String content) throws IOException{
        FileWriter fw = new FileWriter("result.txt");
        fw.write(content);
        // System.out.println(content);
        fw.close();
    }
}
