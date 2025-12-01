import java.io.File;

import hack_assembler.Parser;

public class Main {
    public static void main(String[] args) {
        File file = new File("Main.java");
        try {
            Parser parser = new Parser(file);
            parser.PrintLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
