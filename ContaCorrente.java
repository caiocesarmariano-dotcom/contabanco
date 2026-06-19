public class ContaCorrente extends ContaBancaria {

    private double limite;

    public ContaCorrente(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= getSaldo() + limite) {
            System.out.println("Saque realizado");
        } else {
            System.out.println("Limite excedido");
        }
    }

    @Override
    public String extrato() {
        return super.extrato() + "\nLimite: " + limite;
    }
}