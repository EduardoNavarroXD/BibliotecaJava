package src;

import java.util.Scanner;

public class ControlMenu {
	Scanner entrada;
	public int opcao;
	public ControlMenu() {
		this.entrada = new Scanner(System.in);
		this.opcao	 = 0;
		
	}
	
	public void MostrarMenu() {
		//mostra as opcoes
		System.out.println("\n\nBem vindo(a)\n\n"	  +
					"escolha uma das opções abaixo: " +
					"\n0 sair"						+
					"\n1 cadastrar pessoa"			+
					"\n2 consultar pessoa"			+
					"\n3 atualizar pessoa"			+
					"\n4 excluir pessoa"			
					);
		//coleta a opcao
		opcao = Integer.parseInt(entrada.nextLine());
	}//fim do mostrar menu
	
	public void executar() {
		do {
			this.MostrarMenu();
			switch(this.opcao) {
			case 0:
				System.out.println("Obrigado!");
				break;
			case 1:
				System.out.println("cadastrar!");
			case 3:
				System.out.println("atualizar");
			case 4:
				System.out.println("Deletar");
			default:
				System.out.println("codigo informado invalido!");
				break;
			}// fim do switch
		
			
		}while(this.opcao != 0);
	}//fim do metedo que executa a acao escolhida
	
	
	
	

}// fim da controle
