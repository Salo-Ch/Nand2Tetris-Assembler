package hack_assembler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    private BufferedReader reader;
    private InstType type;

    public Parser (File file) throws FileNotFoundException {
        FileReader fileReader = new FileReader(file);
        reader = new BufferedReader(fileReader);
    }

    public String advance() throws IOException {
        while (true) {
            String line = reader.readLine();
            if (line == null)
                return null;
            
            line.replace(" ", "").replace("\t", "");
            // Interpreting A instructions
            if (line.startsWith("@")) {
                type = InstType.A;
            }
        }
    }

    public InstType instructionType() {
        return type;
    }
}
