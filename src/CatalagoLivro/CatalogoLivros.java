package CatalagoLivro;

import java.util.ArrayList;
import java.util.List;

public class CatalogoLivros {
	//atributos
	private List<Livro> livroList;

	public CatalogoLivros() {
		this.livroList = new ArrayList<>();
	}
	
	public void dicionarLivro(String titulo, String autor, int anoPublicacao) {
		livroList.add(new Livro(titulo, autor, anoPublicacao));
	}
	
	public List<Livro> pesquisarPorAutor(String autor){			//retorna uma lista de livros do autor
		List<Livro> livrosPorAutor = new ArrayList<>(); 	// peparando uma lista com os livros do mesmo autor 
		if (!livroList.isEmpty()) { 					// verifica se a lista não está vazia
			for (Livro l : livroList) {
				if (l.getAutor().equalsIgnoreCase(autor)) {
					livrosPorAutor.add(l);
				}
			}
		}
		return livrosPorAutor;
	}
	
	public List<Livro> pesquisarPorIntervaloAnos(int anoInicial, int anoFinal){
		List<Livro> livroPorIntervaloAnos = new ArrayList<>();
		if (!livroList.isEmpty()) {
			for (Livro l : livroList) {
				if(l.getAnoPublicacao() >= anoInicial && l.getAnoPublicacao() <= anoFinal) {
					livroPorIntervaloAnos.add(l);
				}
			}
		}
		return livroPorIntervaloAnos;
	}
	
	//Pesquisa por titulo e retorna somente o primeiro livro encontrado
	public Livro pesquisarPorTitulo(String titulo) {
		Livro livroPorTitulo = null;			//inicia um objeto do tipo livro
		if(!livroList.isEmpty()) {
			for (Livro l : livroList) {			// verifica livros dentro da lista de livros
				if(l.getTitulo().equalsIgnoreCase(titulo)) {
					livroPorTitulo = l;				//Pegando o objeto encontrado dentro do list e atribuindo a referencia do livroPorTitulo
					break;							//Não precisa continuar a repetição por conta do pedido do exercicio
				}
			}
		}
		return livroPorTitulo;
	}
	
	
	
	public static void main(String[] args) {
		CatalogoLivros catalogoLivros = new CatalogoLivros();
		catalogoLivros.dicionarLivro("Titulo 1", "Autor 1 ", 2021);
		catalogoLivros.dicionarLivro("Titulo 1", "Autor 2 ", 2020);
		catalogoLivros.dicionarLivro("Titulo 2", "Autor 2 ", 2022);
		catalogoLivros.dicionarLivro("Titulo 3", "Autor 3 ", 2023);
		catalogoLivros.dicionarLivro("Titulo 4", "Autor 4 ", 1989);
		
		
		System.out.println(catalogoLivros.pesquisarPorAutor("Autor 2 "));
		System.out.println(catalogoLivros.pesquisarPorIntervaloAnos(2020, 2022));
		System.out.println(catalogoLivros.pesquisarPorTitulo("Titulo 1"));
	}

}
