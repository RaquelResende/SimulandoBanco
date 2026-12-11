import java.util.Scanner;

public class Pagamento {

    public static Scanner sc = new Scanner(System.in);


    public double  lervalor(String mensagem){
    while(true){  
     try { 
       System.out.println(mensagem);
       return Double.parseDouble(sc.nextLine());
     } catch (Exception e) {
       System.out.println("Valor inválido!Erro:" +e);
       return -1;

    }
       
    

   
}
}
}