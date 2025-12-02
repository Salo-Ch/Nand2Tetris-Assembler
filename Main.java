import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import hack_assembler.HackAssembler;

public class Main {
    public static void main(String[] args) {
        HackAssembler assembler;
        try {
            assembler = new HackAssembler(new File(args[0]));
            assembler.Assemble();
        } catch (FileNotFoundException e) {
            System.out.println("Specified file could not be found");
        } catch (IOException e) {
            System.out.println("There was a problem when reading the file");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No file was specified");
        }
    }
}
