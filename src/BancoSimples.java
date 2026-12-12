import java.util.HashMap;
import  java.util.Map;
import java.util.Scanner;

public class BancoSimples {
    public static void main(String[] args) {
        Map<String, String> contas = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        contas.put("102.365.988-89","Ana Paula");
        contas.put("102.632.985-54", "Carla Silva");
       

        System.out.println("Digite seu CPF:");
        String chave = sc.next();

        String titular = contas.get(chave);
        if(titular == null){
                System.out.println("Conta não encontrada!");
            
          
        }else{
            System.out.println("Titular: " + chave + ": " + titular);
        }

       
    }
    
}
