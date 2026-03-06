package br.com.fabricaroupa.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

	public static void main(String[] args) throws SQLException 
	{
		//Criando conexão com o banco de dados a partir da importaçãp do java.sql.connection
		Connection conexao = null;
		//Na linha abaixo, estou armazenando o caminho do BD na variável url
		String url = "jdbc:mysql://localhost:3307/escolaetec";
		conexao = DriverManager.getConnection(url, "root", "*123456HAS*");
		System.out.println("Abriu a conexão.");
		conexao.close();
	}
		
}

