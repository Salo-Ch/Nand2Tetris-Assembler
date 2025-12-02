package hack_assembler;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class HackAssembler {
    private Parser parser;
    private SymbolTable table;

    public HackAssembler (File file) throws FileNotFoundException {
        parser = new Parser(file);
        table = new SymbolTable();
    }

    public void Assemble() throws IOException {
        while (parser.advance()) {
            switch (parser.instructionType()) {
                case InstType.A:
                    
                    break;
                case InstType.C:
                    break;
                case InstType.L:
                    break;
            }
            // if (parser.instructionType() != InstType.C) {
            //     System.out.println(parser.getSymbol());
            // } else {
            //     System.out.println(parser.getDest() + " " + parser.getComp() + " " + parser.getJump());
            //     System.out.println("111" + Code.dest(parser.getDest()) + Code.comp(parser.getComp()) + Code.jump(parser.getJump()));
            // }
        }
    }
}
