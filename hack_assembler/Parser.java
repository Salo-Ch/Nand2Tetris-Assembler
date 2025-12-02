package hack_assembler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Parser {
    private File file;
    private BufferedReader reader;
    
    private InstType type;
    private String symbol;

    private String dest;
    private String comp;
    private String jump;

    public Parser (File file) throws FileNotFoundException {
        this.file = file;
    }
    
    /**
     * Opens the file for editing
     * @throws IOException
    */
   public void open() throws FileNotFoundException {
        FileReader fileReader = new FileReader(file);
        reader = new BufferedReader(fileReader);
    }

    /**
     * Closes the file
     * @throws IOException
     */
    public void close() throws IOException {
        reader.close();
    }

    /**
     * Advances to the next instruction
     * @return Returns true if there is a new instruction and false if the end of the file was reached
     * @throws IOException
     */
    public boolean advance() throws IOException {
        String line;
        //Goes to the next line until it finds one that's a valid instruction, or the end of the file is reached
        while ((line = reader.readLine()) != null) {
            int commentLine = line.indexOf("//", 0);
            if (commentLine != -1) {
                line = line.substring(0, commentLine);
            }
            line = line.strip();

            if (line.length() == 0)
                continue;

            // Interpreting A instructions
            if (line.startsWith("@")) {
                type = InstType.A;
                symbol = line.substring(1);
                return true;
            }
            // Interpreting L instructions
            else if (line.startsWith("(")) {
                type = InstType.L;
                symbol = line.substring(1, line.length() - 1);
                return true;
            }
            // Interpreting C instructions
            else {
                type = InstType.C;

                int iEq = line.indexOf("=");
                int iSc = line.indexOf(";");
                if (iEq != -1)
                    dest = line.substring(0, iEq);
                else
                    dest = "";
                
                if (iSc != -1)
                    jump = line.substring(iSc + 1, line.length());
                else {
                    jump = "";
                    iSc = line.length();
                }

                comp = line.substring(iEq + 1, iSc);
                return true;
            }
        }
        return false;
    }

    public String getSymbol() {
        return symbol;
    }

    public InstType instructionType() {
        return type;
    }

    public String getDest() {
        return dest;
    }
    public String getComp() {
        return comp;
    }
    public String getJump() {
        return jump;
    }
}
