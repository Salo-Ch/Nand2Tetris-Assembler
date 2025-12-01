import java.io.File;

import hack_assembler.Parser;

public class Main {
    public static void main(String[] args) {
        File file;
        try {
            file = new File(args[0]);
        } catch (IndexOutOfBoundsException ioe) {
            System.out.println("No file was specified");
            return;
        }

        try {
            Parser parser = new Parser(file);
            parser.advance();
            parser.advance();
            parser.advance();
            parser.advance();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
    }
}
