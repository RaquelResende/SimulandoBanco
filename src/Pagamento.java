import java.util.Scanner;

public class Pagamento {

    public static Scanner sc = new Scanner(System.in);


    public double  lervalor(String mensagem){
        System.out.println(mensagem);
    if(true){
        return Double.parseDouble(sc.nextLine());
    }else{
        return -1;
    }

   
}}