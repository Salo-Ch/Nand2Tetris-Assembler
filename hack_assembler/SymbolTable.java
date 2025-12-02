package hack_assembler;

import java.util.Map;
import java.util.HashMap;

public class SymbolTable{
    //Could've extended from HashMap, could've even used a HashMap and not done this class at all.
    //This just wraps the HashMap so only the needed methods are exposed.
    private HashMap<String, Integer> table;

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

    public boolean contains(String symbol) {
        return table.containsKey(symbol);
    }

    public int getAddress(String symbol) {
        return table.get(symbol);
    }
}
