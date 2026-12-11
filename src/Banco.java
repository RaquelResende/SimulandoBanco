

public class Banco {
    
    public static void main(String[] args) throws Exception {
        
        System.out.println("Digite o nome do titular:");
        String nome = Pagamento.sc.nextLine();
        
        ContaBancaria conta = new ContaBancaria();
        conta.setTitular(nome);
    
        int opcao = 0;

     do { 
      
      System.out.println("MENÚ BANCARIO\n");
      System.out.println("Titular:" + nome);
      System.out.println("1 Pagamento");
      System.out.println("2 Sacar");
      System.out.println("3 Depósito");
      System.out.println("4 SAIR ");
      System.out.println("Escolha uma opçao ");
            

        try {
           opcao = Integer.parseInt(Pagamento.sc.nextLine());
            
        } catch (Exception e) {
            opcao = -1;
            System.out.println("Opção inválida!Erro:"+ e );
        }
      switch (opcao) {
          case 1 :
              conta.pagamento(); 
              break;

           case 2 :
              conta.sacar();
              break;
           case 3 :
              conta.deposito();
              break;

          case 4 :
              System.out.println("Transação encerrada");
              break;
          default:
                 System.out.println("Opção inválida!");

   

      }
        
     } while (opcao != 4);
    }

     
    
}
