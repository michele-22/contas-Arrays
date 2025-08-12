public class TestaArrays {
    public static void main(String[] args) {
        Conta[] contas = new Conta[10];

        // Criando as contas e definindo saldos
        for (int i = 0; i < contas.length; i++) {
            Conta conta = new ContaCorrente();
            conta.deposita(i * 100.0);
            contas[i] = conta;
        }

        // Imprimindo saldos
        for (int i = 0; i < contas.length; i++) {
            System.out.println("Conta " + i + " - Saldo: " + contas[i].getSaldo());
        }

        // Calculando a média
        double soma = 0;
        for (int i = 0; i < contas.length; i++) {
            soma += contas[i].getSaldo();
        }

        double media = soma / contas.length;
        System.out.println("Média dos saldos: " + media);
    }
}
