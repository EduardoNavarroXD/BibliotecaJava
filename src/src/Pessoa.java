package src;

public class Pessoa {
	
	//1 Maxima da O.O. = Encapsulamento
	private int codigo;
	private long cpf;
	private String nome;
	private String telefone;
	private String email;
	
	public Pessoa() {
		this.codigo = 0;
		this.cpf = 0;
		this.nome = "";
		this.telefone = "";
		this.email = "";
	}// fim do construtor 

	//2 maxima da O.O. = Sobrecarga
	public Pessoa(int codigo, long cpf, String nome, String telefone, String email) {
		this.codigo = codigo;
		this.cpf = cpf;
		this.nome = nome;
		this.telefone = telefone;
		this.email = email;
	}// fim do construtor pessoa
	
	//metodos modificadores - gets -sets
	public int getCodigo() {
		return this.codigo;
	}//fim do get codigo
	
	public long getCPF() {
		return this.cpf;
	}// fim do getCPF
	
	public String getNome() {
		return this.nome;
	}// fim do get nome
	
	public String getTelefone() {
		return this.telefone;
	}// fim do get telefone
	
	public String getEmail() {
		return this.email;
	}//fim do get email
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}// fim do setCodigo
	
	public void setCPF(long cpf) {
		this.cpf = cpf;
	}// fim do set cpf
	
	public void setNome(String nome) {
		this.nome = nome;
	}// fim do set nome
	
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}// fim do set telefone
	
	public void setEmail(String email) {
		this.email = email;
	}// fim do set email
	
	public String imprimir() {
		return "Codigo: "               + getCodigo() +
				"\nCPF: "               + getCPF()    +
				"\nNome:"               + getNome()   +
				"\nTelefone:"           + getTelefone() +
				"\nEmail:"              + getEmail();
	}//fim do imprimir
	
}// fim da classe
