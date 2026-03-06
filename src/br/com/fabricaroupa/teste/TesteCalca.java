package br.com.fabricaroupa.teste;

import javax.swing.JOptionPane;

import br.com.fabricaroupa.model.Calca;

public class TesteCalca {

	public static void main(String[] args) 
	{	
		Calca calca1 = new Calca();
		
		calca1.setTipoTecido(JOptionPane.showInputDialog("Insira o tecido da calça: "));
		calca1.setCor(JOptionPane.showInputDialog("Insidra a cor da calça: "));
		calca1.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Insira o peso da calça: ")));
		calca1.setQuantidadeBotao(Integer.parseInt(JOptionPane.showInputDialog("Insira a quantidade de botões da calça: ")));
		
		System.out.println("A calça especificada é feita do tecido: " + calca1.getTipoTecido() + 
							"\nDe cor: " + calca1.getCor() +
							"\nPesa: " + calca1.getPeso() + " gramas" +
							"\nTem: " + calca1.getQuantidadeBotao() + " botões");
	}

}
