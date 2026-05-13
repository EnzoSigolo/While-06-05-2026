package DesafiosWHILE;

import java.util.Random;
import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ran = new Random();

		int dragao;
		int direcao;
		int pontos = 1;

		dragao = ran.nextInt(1, 3);

		System.out.println("voce esta em uma caverna. escolha a direção: esquerda(1) frente(2) direita(3)");
		direcao = ler.nextInt();
		
		while (direcao != dragao) {
			System.out.println("voce passou e encontrou um tesouro. escolha a direção novamente: esquerda(1) frente(2) direita(3)");
			direcao = ler.nextInt();

			dragao = ran.nextInt(1, 3);

			pontos++;
		}

		ler.close();

		if (pontos == 1) {
			pontos = pontos - 1;
		}

		if (direcao == dragao) {
			System.out.println("voce perdeu");
			System.out.println("pontos: " + pontos);
		}
	}
}