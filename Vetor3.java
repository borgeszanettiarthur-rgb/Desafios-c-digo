import java.util.Scanner;

public class Vetor3 {
	public static void main(String[] args){
		int quantidadeAlunos, quantidadeDisciplinas, aprovados = 0, reprovados = 0, aluno;
		int disciplina;
		double mediaGeral, somaNotas = 0, somaMedias = 0;
		String[] nomes;
		double[][] notas;
		double[] medias;
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Quantidade de alunos: ");
		quantidadeAlunos = entrada.nextInt();
		
		System.out.print("Quantidade de disciplinas: ");
		quantidadeDisciplinas = entrada.nextInt();
		
		nomes = new String[quantidadeAlunos];
		notas = new double[quantidadeAlunos][quantidadeDisciplinas];
		medias = new double[quantidadeAlunos];
		
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			entrada.nextLine();
			System.out.print("Nome do aluno " + (aluno + 1) + ": ");
			nomes[aluno] = entrada.nextLine();
			
			for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1) {
				System.out.print("Nota da disciplina " + (disciplina + 1) + " para " + nomes[aluno] + ": ");
				notas[aluno][disciplina] = entrada.nextDouble();
				somaNotas = somaNotas + notas[aluno][disciplina];
			}
			
			medias[aluno] = somaNotas / quantidadeDisciplinas;
			somaMedias = somaMedias + medias[aluno];
			
			if (medias[aluno] >= 6.0) {
				aprovados = aprovados + 1;
			} else {
				reprovados = reprovados + 1;
			}
		}
		
		mediaGeral = somaMedias / quantidadeAlunos;
		
		System.out.println("===== RELATORIO DA TURMA =====");
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Aluno: " + nomes[aluno]);
			for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1) {
				System.out.println("Disciplina" + (disciplina + 1) + ": " + notas[aluno][disciplina]);
			}
			System.out.println("Media individual: " + medias[aluno]);
		}
		
		System.out.println("Media geral da turma: " + mediaGeral);
		System.out.println("Alunos com media igual ou superior a 6,0: " + aprovados);
		System.out.println("Alunos com media inferior a 6,0: " + reprovados);
		
	}
}

/* Bem este código irá ler quantos alunos tem, e a quantidade de disciplinas, para cada disciplina o algoritmo vai pedir qual o nome
e as notas de cada aluno, no final o código irá exibir um relatório com o nome de cada aluno, a quantidade de disciplina, 
a média individual, a média GERAL e quantidade de Alunos com media menor, igual ou superior a 6,0 */
