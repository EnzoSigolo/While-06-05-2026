package DesafiosWHILE;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		String[] gabarito = {"A", "B", "C", "D", "E", "E", "D", "C", "B", "A"};
		int alunos = 0;
		int notas = 0;
		String continuar = "S";
		
		while (continuar.equalsIgnoreCase("S")) {
			int acertos = 0;
			
			System.out.println("aluno " + (alunos + 1));
			
			for (int i = 0; i < 10; i++) {
				System.out.println("resposta da questão " + (i + 1) + ": ");
				String res = ler.next();
				
				if (res.equalsIgnoreCase(gabarito[i])) {
					acertos++;
				}
			}
			
			System.out.println("nota: " + acertos);
			
			notas += acertos;
			alunos++;
			
			System.out.println("outro aluno irá fazer a prova? (S/N)");
			continuar = ler.next();
		}
		
		ler.close();
		
		double media = notas / alunos;
		
		System.out.println("total de alunos: " + alunos);
		System.out.println("media total: " + media);
	}
}