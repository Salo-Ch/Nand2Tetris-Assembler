package hack_assembler;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class HackAssembler {
    private Parser parser;
    private SymbolTable table;

    public HackAssembler (File inputFile) throws FileNotFoundException {
        parser = new Parser(inputFile);
        table = new SymbolTable();
    }
    
    /**
     * Does the whole assembly process, in two passes.
     * Outputs the new .hack file to the disk.
     * @param outputFile
     * @throws IOException
     */
    public void Assemble(File outputFile) throws IOException {
        firstPass();
        secondPass(outputFile);
    }
    
    /**
     * Does the first pass through the file, only looking at labels and adding them to the symbol table
     * @throws IOException
     */
    public void firstPass() throws IOException {
        parser.open();
        int lineCounter = 0;
        while (parser.advance()) {
            if (parser.instructionType() == InstType.L)
                table.addEntry(parser.getSymbol(), lineCounter);
            else
                lineCounter ++;
        }
        parser.close();
    }

     /**
      * Does the second pass through the file, and starts writing the output file.
      * Writes to the new file line by line as they get translated.
      * @param outputFile The new file to be created or overwritten
      * @throws IOException
      */
    public void secondPass(File outputFile) throws IOException {
        //Creates the new .hack file
        outputFile.createNewFile();
        FileWriter writer = new FileWriter(outputFile);
        //Reopens the parser
        parser.open();
        String instruction;
        boolean firstLine = true;
        while((instruction = translateInstruction()) != null) {
            //Don't write a newline it's the 1st instruction or it's a label
            if (!firstLine && parser.instructionType() != InstType.L)
                writer.write("\n");

            writer.write(instruction);

            if (firstLine)
                firstLine = false;
        }
        parser.close();
        writer.close();
    }

    /**
     * Translates the A and C instructions into binary, and advances the parser by one.
     * If the instruction is a label, it will output an empty String.
     * This is for the second pass, taking into account symbols.
     * @return The current instruction in binary.
     * @throws IOException
     */
    public String translateInstruction() throws IOException {
        if (!parser.advance())
            return null;
        String binary = "";
        switch (parser.instructionType()) {
            case InstType.A:
                int value;
                //Tries to treat it as an integer, otherwise it's a symbol
                try {
                    value = Integer.parseInt(parser.getSymbol());
                } catch (NumberFormatException e) {
                    String symbol = parser.getSymbol();
                    if (!table.contains(symbol))
                        table.addEntry(symbol);
                    value = table.getAddress(symbol);
                }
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
