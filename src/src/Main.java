package src;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int codigo;
		long CPF;
		String nome;
		String telefone;
		String email;
		Endereco endereco;
		Pessoa pessoa;
		int codigoEndereco;
		String logradouro;
		int numero;
		String bairro;
		String complemento;
		String cidade;
		String estado;
		String uf;
		long CEP;
		
		//Variavel que representa a entrada via console
		Scanner entrada = new Scanner(System.in);
		
		//coletar os dados
		System.out.println("\nInforme um codigo: ");
		codigo = Integer.parseInt(entrada.nextLine());
		
		System.out.println("\nInforme um CPF: ");
		CPF		= Long.parseLong(entrada.nextLine());
		
		System.out.println("\nInforme o nome: ");
		nome	= entrada.nextLine();

		System.out.println("\nInforme o telefone: ");
		telefone	= entrada.nextLine();
		
		System.out.println("\nInforme o email: ");
		email 	= entrada.nextLine();
		
		//------ coletar dados do endereco
		
		System.out.println("\nInforme um codigo de endereco: ");
		codigoEndereco = Integer.parseInt(entrada.nextLine());
		
		System.out.println("\nInforme o logradouro; ");
		logradouro = entrada.nextLine();
		
		System.out.println("\nInforme o numero: ");
		numero = Integer.parseInt(entrada.nextLine());
		
		System.out.println("\nInforme o bairro: ");
		bairro	= entrada.nextLine();

		System.out.println("\nInforme o complemento: ");
		complemento	= entrada.nextLine();
		
		System.out.println("\nInforme a cidade: ");
		cidade	= entrada.nextLine();

		System.out.println("\nInforme o estado: ");
		estado	= entrada.nextLine();
		
		System.out.println("\nInforme o UF: ");
		uf	= entrada.nextLine();
		
		System.out.println("\nInforme o CEP: ");
		CEP	= Long.parseLong(entrada.nextLine());
		
		//criar o objeto endereço:
		endereco = new Endereco(codigo, logradouro, numero, bairro, complemento, cidade, estado, uf, CEP);
		pessoa 	 = new Pessoa(codigo, CPF, nome, telefone, email, endereco);
		
		System.out.println(pessoa.imprimir());
	}// fim do método

}// fim da classe
