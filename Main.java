import java.io.File;

import hack_assembler.Code;
import hack_assembler.InstType;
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
            while (parser.advance()) {
                if (parser.instructionType() != InstType.C) {
                    System.out.println(parser.getSymbol());
                } else {
                    System.out.println(parser.getDest() + " " + parser.getComp() + " " + parser.getJump());
                    System.out.println("111" + Code.dest(parser.getDest()) + Code.comp(parser.getComp()) + Code.jump(parser.getJump()));
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
    }
}
