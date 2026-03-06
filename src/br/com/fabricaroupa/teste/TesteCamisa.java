package br.com.fabricaroupa.teste;

import javax.swing.JOptionPane;

import br.com.fabricaroupa.model.Camisa;

public class TesteCamisa {

	public static void main(String[] args) 
	{
		Camisa camisa1 = new Camisa();
		
		camisa1.setTipoTecido(JOptionPane.showInputDialog("Insira o tecido da camisa: "));
		camisa1.setCor(JOptionPane.showInputDialog("Insira a cor da camisa: "));
		camisa1.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Insira o peso da camisa: ")));
		camisa1.setTipoManga(JOptionPane.showInputDialog("Insira o tipo da manga: "));
		
		System.out.println("A camisa especificada é feita do tecido: " + camisa1.getTipoTecido() + 
							"\nDe cor: " + camisa1.getCor() +
							"\nPesa: " + camisa1.getPeso() + " gramas" +
							"\nTem: " + camisa1.getTipoManga());
		
		
	}

}
