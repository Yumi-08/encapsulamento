package encapsulamento.contaBancaria;

public class ContaBancaria {
	// atributo privado
	private double saldo;

	// construtor para inicializar o saldo
	public ContaBancaria(double saldoInicial) {
		if (saldoInicial >= 0) {
			this.saldo = saldoInicial;
		} else {
			this.saldo = 10000;
		}
	}

	// getteer para o saldo
	public double getSaldo() {
		return saldo;
	}

	// metodos para depositar dinheiro (só aceita valores positivos)
	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		} else {
			System.out.println("saque inválido! Verifique o valor.");
		}
	}

	public void sacar(double valor) {
		if (valor > 0 && valor <= saldo) {
			saldo -= valor;
		} else {
			System.out.println("saque inválido! Verifique o valor.");
		}
	}
}
