public class Main {

    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente("Joao", 1000, 500);

        ContaPoupanca cp = new ContaPoupanca("Maria", 2000, 0.05);

        cc.depositar(200);
        cc.sacar(1200);

        cp.renderJuros();

        ContaBancaria[] contas = {cc, cp};

        for (ContaBancaria conta : contas) {
            System.out.println("----------------");
            System.out.println(conta.extrato());
        }
    }
}