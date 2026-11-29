import java.util.Scanner;
public class Enquanto6 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		String nomeLivro;
		int quantExemplares, quantEmprestimos, quantSolicitada, varCn;
		
		System.out.print("Digite o nome do livro: ");
		nomeLivro = entrada.nextLine();
		System.out.print("Digite a quantidade de exemplares a registrar: ");
		quantExemplares = entrada.nextInt();
		System.out.print("Quantos empréstimos quer registrar?: ");
		quantEmprestimos = entrada.nextInt();
		
		for (varCn = 1; varCn <= quantEmprestimos; varCn = varCn + 1) {
			System.out.println("========= Empréstimo " + varCn + " ==========");
			System.out.print("Quantos exemplares você quer?: ");
			quantSolicitada = entrada.nextInt();
			if (quantSolicitada > 0 && quantExemplares >= quantSolicitada) {
				quantExemplares = quantExemplares - quantSolicitada;
				System.out.println("Livro emprestado: " + nomeLivro);
				System.out.println("Quantidade de exemplares restantes: " + quantExemplares);
			} else {
				System.out.println("Não é possível realizar o empréstimo!");
				System.out.println("Falta de exemplares");
				System.out.println("Exemplares disponível: " + quantExemplares);
			}
		}
		System.out.println("Registro de empréstimos finalizado com sucesso!");
		System.out.println("Total de exemplares restantes: " + quantExemplares);
	}
}
/*O algoritmo pede o nome do livro e quantos exemplares e empréstimos quer registrar, assim enquanto a quantidade de empréstimos não for alcançada vai pedir quantos exemplares deseja mostrando: 
O nome do livro que quer emprestado e a quantidade de exemplares restante, caso ultrapasse a quantidade de exemplares irá mostrar "Falta de exemplares" ou "Não é possível realizar o empréstimo!".
E só finalizará se o registro de empréstimos for finalizado com sucesso.*/
