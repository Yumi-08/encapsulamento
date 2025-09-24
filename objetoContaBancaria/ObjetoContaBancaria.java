package encapsulamento.objetoContaBancaria;

import java.util.Scanner;

import encapsulamento.contaBancaria.ContaBancaria;

public class ObjetoContaBancaria {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double depositarValor, saldovalor;

		ContaBancaria conta = new ContaBancaria(1000);
		System.out.println(conta.getSaldo());
		
        System.out.print("informe seu deposito: ");
		 depositarValor = ler.nextDouble();
		 conta.depositar(depositarValor);
		 System.out.println(conta.getSaldo());

		 System.out.print("informe o quanto vai sacar: ");
		 saldovalor = ler.nextDouble();
		 conta.sacar(saldovalor);
		 
		System.out.println(conta.getSaldo());

	}
}
