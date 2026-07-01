/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciadorXmls;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author SUPORTE 03
 */
public class Conexao {
    
    private static String URL = "jdbc:sqlserver://localhost:1433;databaseName=SISTEMASALE;encrypt=true;trustServerCertificate=true;";
    private static final String USUARIO = "";
    private static final String SENHA = "";

    public static Connection conectar() {
        try {
            // Carrega o driver JDBC
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            String fullUrl = URL + ";encrypt=true;" 
                       + "trustServerCertificate=true;sslProtocol=TLSv1";
            
            // Tenta se conectar
            Connection conexao = DriverManager.getConnection(fullUrl, USUARIO, SENHA);
            return conexao;

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,"Driver JDBC não encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro ao conectar com o banco.\n"
                    + "Dados do emitente não encontrado!");
            e.printStackTrace();
        }
        return null;
    }
    
}
