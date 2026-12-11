
import java.util.HashMap;
import java.util.Map;

public class BancoComposto {
    public static void main(String[] args) {
        // Map<String, String> contas = new HashMap<>();
        Map<String, Map<String, String>> contas = new HashMap<>();
        Map<String, String> dadosAna = new HashMap<>();
        dadosAna.put("102.365.988-89", "Ana Paula");
        dadosAna.put("senha", "123");
        contas.put("102.365.988-89", dadosAna);
     
        

   
    }
}
