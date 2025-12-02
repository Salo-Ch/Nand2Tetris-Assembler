package hack_assembler;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class HackAssembler {
    private Parser parser;
    private SymbolTable table;

    public HackAssembler (File file) throws FileNotFoundException {
        parser = new Parser(file);
        table = new SymbolTable();
    }

    public void Assemble(File newFile) throws IOException {
        newFile.createNewFile();
        try (FileWriter writer = new FileWriter(newFile)) {
            String instruction;
            boolean firstLine = true;
            while((instruction = translateInstruction()) != null) {
                if (!firstLine)
                    writer.write("\n");
                writer.write(instruction);
                firstLine = false;
            }
        } catch (IOException e) {
            System.out.println(e.toString());
        }
    }

    public String translateInstruction() throws IOException {
        if (!parser.advance())
            return null;
        String binary = "";
        switch (parser.instructionType()) {
            case InstType.A:
                int value = Integer.parseInt(parser.getSymbol());
                binary = String.format("%16s", Integer.toBinaryString(value)).replace(' ', '0');
                break;
            case InstType.C:
                binary = "111" + Code.comp(parser.getComp()) + Code.dest(parser.getDest()) + Code.jump(parser.getJump());
                break;
            case InstType.L:
                break;
        }
        return binary;
    }
}
