package hack_assembler;

public class Code {
    /**
     * Returns the binary form of an input dest text
     * @param text Symbolic representation of dest
     * @return Binary representation of dest
     */
    public static String dest(String text) {
        String bin;
        switch (text) {
            case "M":
                bin = "001";
                break;
            case "D":
                bin = "010";
                break;
            case "DM", "MD":
                bin = "011";
                break;
            case "A":
                bin = "100";
                break;
            case "AM":
                bin = "101";
                break;
            case "AD":
                bin = "110";
                break;
            case "ADM", "AMD":
                bin = "111";
                break;
            default:
                bin = "000";
                break;
        }
        return bin;
    }

    /**
     * Returns the binary form of an input comp text
     * @param text Symbolic representation of comp
     * @return Binary representation of comp
     */
    public static String comp(String text) {
        boolean a = text.contains("M");
        String bin = a ? "1" : "0";
        text = text.replace('M', 'A');
        switch (text) {
            case "0":
                bin += "101010";
                break;
            case "1":
                bin += "111111";
                break;
            case "-1":
                bin += "111010";
                break;
            case "D":
                bin += "001100";
                break;
            case "A":
                bin += "110000";
                break;
            case "!D":
                bin += "001101";
                break;
            case "!A":
                bin += "110001";
                break;
            case "-D":
                bin += "001111";
                break;
            case "-A":
                bin += "110011";
                break;
            case "D+1":
                bin += "011111";
                break;
            case "A+1":
                bin += "110111";
                break;
            case "D-1":
                bin += "001110";
                break;
            case "A-1":
                bin += "110010";
                break;
            case "D+A":
                bin += "010011";
                break;
            case "D-A":
                bin += "010011";
                break;
            case "A-D":
                bin += "000111";
                break;
            case "D&A":
                bin += "000000";
                break;
            case "D|A":
                bin += "010101";
                break;
        }
        return bin;
    }

    /**
     * Returns the binary form of an input jump text
     * @param text Symbolic representation of jump
     * @return Binary representation of jump
     */
    public static String jump(String text) {
        String bin;
        switch (text) {
            case "JGT":
                bin = "001";
                break;
            case "JEQ":
                bin = "010";
                break;
            case "JGE":
                bin = "011";
                break;
            case "JLT":
                bin = "100";
                break;
            case "JNE":
                bin = "101";
                break;
            case "JLE":
                bin = "110";
                break;
            case "JMP":
                bin = "111";
                break;
            default:
                bin = "000";
                break;
        }
        return bin;
    }
}
