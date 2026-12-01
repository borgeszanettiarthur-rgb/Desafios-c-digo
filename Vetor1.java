import java.util.Scanner;

public class Vetor1 {
	public static void main(String[] args){
		String disciplina;
		int qtd, i, aprovados, reprovados;
		double soma, media;
		
		Scanner entrada = new Scanner(System.in);
		
		double[] notas = new double[4];
		soma = 0;
		aprovados = 0;
		reprovados = 0;
		
		System.out.print("Informe a quantidade de alunos: ");
		qtd = entrada.nextInt();
		entrada.nextLine();
		System.out.print("Digite a disciplina: ");
		disciplina = entrada.nextLine();
		
		for (i = 0; i < qtd; i = i + 1) {
			System.out.print("Digite a média do aluno " + (i + 1) + ": ");
			notas[i] = entrada.nextInt();
			soma = soma + notas[i];
			
			if (notas[i] >= 6) {
				aprovados = aprovados + 1;
			} else {
				reprovados = reprovados + 1;
			}
		}
		media = soma / qtd;
		
		for (i = 0; i < qtd; i = i + 1) {
			System.out.println("Média do aluno [" + (i + 1) + "] " + notas[i]);
		}
		System.out.println("Disciplina: " + disciplina);
		System.out.println("Média geral: " + media);
		System.out.println("Número de aprovados: " + aprovados);
		System.out.println("Número de reprovados: " + reprovados);
		
		/*O algoritmo irá ler a quantidade de alunos, disciplina e a média que cada aluno
		fez em cada disciplina. Assim mostrando quais foram aprovados e reprovados, e a
		média geral da turma em si.*/

	}
}