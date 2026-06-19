public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {
        double juros = getSaldo() * taxaRendimento;
        depositar(juros);
    }

    @Override
    public String extrato() {
        return super.extrato() + "\nTaxa: " + taxaRendimento;
    }
}