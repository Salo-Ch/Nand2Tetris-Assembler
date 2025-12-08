package hack_assembler;

import java.util.Map;
import java.util.HashMap;

public class SymbolTable{
    private Map<String, Integer> table;

    private int nextVarEntry = 16;

    public SymbolTable () {
        table = new HashMap<String, Integer>();
        for (int i = 0; i < 16; i++) {
            table.put("R" + Integer.toString(i), i);
        }
        Map<String,Integer> predefined = Map.of(
            "SCREEN", 16384,
            "KBD", 24576,
            "SP", 0,
            "LCL", 1,
            "ARG", 2,
            "THIS", 3,
            "THAT", 4
        );
        table.putAll(predefined);
    }

    public void addEntry(String symbol, int address) {
        table.put(symbol, address);
    }
    //In case of a new variable
    public void addEntry(String symbol) {
        table.put(symbol, nextVarEntry++);
    }

    public boolean contains(String symbol) {
        return table.containsKey(symbol);
    }

    public int getAddress(String symbol) {
        return table.get(symbol);
    }
}
