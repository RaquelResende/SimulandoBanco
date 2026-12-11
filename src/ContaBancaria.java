public class ContaBancaria extends  Pagamento{


    private String titular;
    private double saldo;
    
    // construtores vazio e preenchido
    public ContaBancaria(){ }
    public ContaBancaria(String titular){
        setTitular(titular);
        this.saldo = 0.0; 
    }
    // getters e setters
    // titular
    public String getTitular(){
        return titular;
    }
    public void setTitular(String titular){

        this.titular = titular;
    }
    // Saldo
    public double getSaldo(){
        return saldo;
    }
    
    // Pagamento
    void pagamento() { 
        // verificar valor digitado (> 0)
        // double valor = 0;
        double valor = lervalor("Digite o valor do pagamento");
        if (valor <= 0) {
            System.out.println("Valor Inválido!");
            return;
        }
        // verificar saldo (Valor <= saldo)
        if (valor > saldo) {
            System.out.println("Saldo Insuficiente para o pagamento!");
            return;
        }
        // realizar a operação
        saldo = saldo - valor;
        System.out.println("Pagamento de R$ " + valor + " Realizado!\n");
        System.out.println("Saldo Atualizado: " + saldo);
    }
    // Saque
    void sacar() {
        // verificar valor digitado (> 0)
        // double valor = 0;
        double valor = lervalor("Digite o valor do saque");
        if (valor <= 0) {
            System.out.println("Valor Inválido!");
            return;
        }
        // verificar saldo (Valor <= saldo)
        if (valor > saldo) {
            System.out.println("Saldo Insuficiente para o pagamento!");
            return;
        }
        // realizar a operação
        saldo = saldo - valor;
        System.out.println("Saque de R$ " + valor + " Realizado!\n");
        System.out.println("Saldo Atualizado: " + saldo);
     }
    // Depósito
    void deposito() {
         double valor = lervalor("Digite o valor do Deposito");
        // verificar valor digitado (> 0)
        // double valor = 0;
        if (valor <= 0) {
            System.out.println("Valor Inválido!");
            return;
        }
        // realizar a operação
        saldo = saldo + valor;
        System.out.println("Deposito de R$ " + valor + " Realizado!\n");
        System.out.println("Saldo Atualizado: " + saldo);
     }
    // Saldo
    void saldo() {
        System.out.println("----- SALDO -----");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo..: R$ " + saldo);
        System.out.println("-------------------");
     }

     public void setSaldoInterno(double novo){
        this.saldo = novo;
     }

}

