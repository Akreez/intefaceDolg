/*
* File: Write.java
* Author: Kövesdi Ákos
* Copyright: 2025, Kövesdi Ákos
* Group: Szoft IIN
* Date: 2025-10-27
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
import java.util.Scanner;

public class Write {
    public void startWrite(){
        ContentWriter cw = new ContentWriter();
        Scanner sc = new Scanner(System.in);
        System.out.print("Szöveg: ");
        String content = sc.nextLine();
        cw.writeContent(content);
        sc.close();
    }
}
