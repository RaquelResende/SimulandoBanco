public class ContaCorrente extends ContaBancaria {

    private double limite;

    // construtores 
    public ContaCorrente(String titular, double limite) {
        super(titular);
        setLimite(limite);
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        // Verificar   
    }

    @Override
    void sacar() {
        double valor = lervalor("Digite o valor de Saque:");
        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }
        if (valor > getSaldo() + limite) {
            System.out.println("Saldo + o limite insuficiente!");
            return;
        }
        setSaldoInterno(getSaldo() - valor);
        System.out.println("Saque de R$ " + valor + " realizado!");

    }

}
