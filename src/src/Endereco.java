package src;

public class Endereco {
	private int codigo;
	private String logradouro;
	private int numero;
	private String bairro;
	private String complemento;
	private String cidade;
	private String estado;
	private String uf;
	private long CEP;
	
	public Endereco() {
		this.setCodigo     	(0);
		this.setLogradouro 	("");
		this.setNumero 	   	(0);
		this.setBairro     	("");
		this.setComplemento	("");
		this.setCidade     	("");
		this.setEstado     	("");
		this.setUF		   	("");
		this.setCEP        	(0);
	}//fim do construtor
	
	public Endereco(int codigo, String logradouro, int numero, String bairro, String complemento, 
					String cidade, String estado, String uf, long CEP)
	{
		this.setCodigo      (codigo);
		this.setLogradouro 	(logradouro);
		this.setNumero 	 	(numero);
		this.setBairro		(bairro);
		this.setComplemento (complemento);
		this.setCidade		(cidade);
		this.setEstado		(estado);
		this.setUF			(uf);
		this.setCEP 		(CEP);
	}// fim do construtor
	
	public int getCodigo() {
		return this.codigo;
	}
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	
	public String getLogradouro() {
		return this.logradouro;
	}// fim do getLogradouro
	
	public int getNumero() {
		return this.numero;
	}// fim do metodo getNumero
	
	public String getBairro( ) {
		return this.bairro;
	}// fim do getBairro
	
	public String getComplemento() {
		return this.complemento;
	}//fim do getComplemento
	
	public String getCidade() {
		return this.cidade;
	}//fim do getCidade
	
	public String getEstado() {
		return this.estado;
	}//fim do getEstado
	
	public String getUF() {
		return this.uf;
	}//fim do getUF
	
	public long getCEP() {
		return this.CEP;
	}//fim do getCEP
	
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	
	public void setNumero(int numero) {
		this.numero = numero;
	}
	
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public void setUF(String uf) {
		this.uf = uf;
	}
	
	public void setCEP(long CEP) {
		this.CEP = CEP;
	}
	
	public String imprimir() {
		return "Logradouro: "             + getLogradouro() +
				"\nNumero: "              + getNumero()    +
				"\nBairro:"               + getBairro()   +
				"\nComplemento:"          + getComplemento() +
				"\nCidade:"               + getCidade() +
				"\nEstado:"               + getEstado() +
				"\nUF:"              	  + getUF() +
				"\nCEP:"             	  + getCEP();
	}//fim do imprimir
	
}// fim da classe
