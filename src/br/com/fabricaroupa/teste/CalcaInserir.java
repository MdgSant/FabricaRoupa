package br.com.fabricaroupa.teste;

import java.sql.Connection;

import javax.swing.JOptionPane;

import br.com.fabricaroupa.conexao.Conexao;
import br.com.fabricaroupa.dao.CalcaDAO;
import br.com.fabricaroupa.model.Calca;

public class CalcaInserir {

	public static void main(String[] args) 
	{

		Connection con = Conexao.abrirConexao();

		Calca calca = new Calca();
		CalcaDAO calcadao = new CalcaDAO(con);////////
		
		calca.setTipoTecido(JOptionPane.showInputDialog("Insira o tecido da calça: "));
		calca.setCor(JOptionPane.showInputDialog("Insidra a cor da calça: "));
		calca.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Insira o peso da calça: ")));
		calca.setQuantidadeBotao(Integer.parseInt(JOptionPane.showInputDialog("Insira a quantidade de botões da calça: ")));
		System.out.println(calcadao.inserir(calca));
		Conexao.fecharConexao(con);
		
		/*calca.setTipoTecido("Couro dois");
		calca.setCor("Verde");
		calca.setPeso(400);
		calca.setQuantidadeBotao(2);*/
		
		
	}

}
