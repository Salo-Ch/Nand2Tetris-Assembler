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
            line = line.strip();

            // Interpreting A instructions
            if (line.startsWith("@")) {
                type = InstType.A;
                //Assuming no symbols nor comments for now
                int addr = Integer.parseInt(line.substring(1));
                char[] rawChars = Integer.toBinaryString(addr).toCharArray();
                char[] binaryChars = "0000000000000000".toCharArray();
                int diff = binaryChars.length - rawChars.length;
                for (int i = 0; i < rawChars.length; i++) {
                    binaryChars[i+diff] = rawChars[i];
                }
                String out = new String(binaryChars);
                System.out.println(out);
                return out;
            }
        }
    }

    public InstType instructionType() {
        return type;
    }
}
