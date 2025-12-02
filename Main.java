import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import hack_assembler.*;

public class Main {
    public static void main(String[] args) throws IOException {
        HackAssembler assembler;
        try {
            assembler = new HackAssembler(new File(args[0]));
            String outFileName;
            if (args.length > 1)
                outFileName = args[1];
            else {
                if (args[0].endsWith(".asm"))
                    outFileName = args[0].substring(0, args[0].length() - 4) + ".hack";
                else
                    outFileName = args[0] + ".hack";
            }
            File outputFile = new File(outFileName);
            assembler.Assemble(outputFile);
        } catch (FileNotFoundException e) {
            System.out.println("Specified file could not be found");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No file was specified");
        }
    }
}
