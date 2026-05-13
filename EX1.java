package DesafiosWHILE;

import java.util.Random;
import java.util.Scanner;

public class EX1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ran = new Random();

		int num = 0;
		int chute = 0;
		int tentativas = 1;

		num = ran.nextInt(100);

		System.out.println("Escolha um numero de 0 a 100: ");
		chute = ler.nextInt();

		while (chute != num) {
			if (chute > num) {
				System.out.println("numero muito alto. tente novamente");
				chute = ler.nextInt();
			}
			else {
				System.out.println("numero muito baixo. tente novamente");
				chute = ler.nextInt();
			}
			tentativas++;
		}

		ler.close();

		if (chute == num) {
			System.out.println("voce acertou");
			System.out.println("tentativas: " + tentativas);
		}
	}
}