
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BancoComposto {
    public static void main(String[] args) {
        // Map<String, String> contas = new HashMap<>();
        Map<String, Map<String, String>> contas = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        Map<String, String> dadosAna = new HashMap<>();
        dadosAna.put("102.365.988-89", "Ana Paula");
        dadosAna.put("senha", "123");
        contas.put("102.365.988-89", dadosAna);

        Map<String, String> dadosCarla = new HashMap<>();
        dadosCarla.put("102.632.985-54", "Carla");
        dadosCarla.put("Senha", "123");
        contas.put("134566-5", dadosCarla);

        Map<String, String> dadosBruno = new HashMap<>();
        dadosBruno.put("123.345.234-54", "Bruno Souza");
        dadosBruno.put("Senha", "123");
        contas.put("123455-6", dadosBruno);

     

        System.out.println("Digite o CPF:");
        String CPF = sc.next();

        System.out.println("Digite o Senha:");
        String senha = sc.next();
       
        Map<String, String> validar = contas.get(CPF);
       
       
       System.out.println(contas.containsKey(CPF));
       if(!validar.containsKey(CPF) ){
        System.out.println("Conta nao encontrada");

       }else{
         String senhaCadastrada = validar.get(senha);
          if(senha.equals(senhaCadastrada)){
            System.out.println("Acesso autorizado");
            System.out.println(validar.get(senha));
          }else{
            System.out.println("CONTA NAO ENCONTRADA!");
          }
       }

   
    }
}
