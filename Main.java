import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        HackAssembler assembler;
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
    }
}
