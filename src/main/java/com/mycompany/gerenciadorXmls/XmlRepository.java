/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciadorXmls;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 *
 * @author SUPORTE 03
 */
public class XmlRepository {
    
    XmlEntity consultarEmpresa(){

        String sqlNome = "SELECT B_NOMEEMP, X_AMB, CONF_SERIENFCE FROM TB_DADOSEMP";

    try (Connection conn = Conexao.conectar()){
        
        XmlEntity entity = new XmlEntity();
            
        try (PreparedStatement stmtNome = conn.prepareStatement(sqlNome)){
            ResultSet rsNome = stmtNome.executeQuery();
            
            if (rsNome.next()){
                entity.setEmpresa(rsNome.getString("B_NOMEEMP"));
                entity.setSerieNfe(Integer.parseInt(rsNome.getString("X_AMB")));
                entity.setSerieNfce(Integer.parseInt(rsNome.getString("CONF_SERIENFCE")));
            }
        }
        
        return entity;

        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return null;
    }
    
    List<XmlEntity>buscarNotasPorPeriodo(String periodoInicial, String periodoFinal){
        
        List<XmlEntity> lista = new ArrayList<>();

            String sql = "SELECT B_NFE AS NUMERACAO, "
                    + "B_HORAS AS CHAVE, "
                    + "B_DEST AS DESTINATARIO, "
                    + "B_VALOR AS VALOR, "
                    + "B_DATAEMIS AS DATAEMISSAO, "
                    + "B_FORMA AS TIPO, "
                    + "B_DADOSNFE AS DADOSNFE, "
                    + "B_DADOSNFE_RET AS DADOSNFERET "
                    + "FROM TB_NFES "
                    + "WHERE convert(DATE, b_dataemis, 103) BETWEEN ? AND ? "
                    + "ORDER BY convert(DATE, b_dataemis, 103), NUMERACAO";

        try (Connection conn = Conexao.conectar()){
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    
                stmt.setString(1, periodoInicial);
                stmt.setString(2, periodoFinal);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        XmlEntity entity = new XmlEntity();
                        
                        entity.setNumeracao(rs.getInt("NUMERACAO"));
                        entity.setChave(rs.getString("CHAVE"));
                        entity.setDestinatario(rs.getString("DESTINATARIO"));
                        
                        NumberFormat formatoReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
                        double valor = Double.parseDouble(rs.getString("VALOR"));
                        entity.setValor(formatoReal.format(valor));
                        
                        entity.setDataEmissao(rs.getString("DATAEMISSAO"));
                        entity.setTipo(rs.getString("TIPO"));
                        entity.setConteudoXml(rs.getString("DADOSNFE"));
                        entity.setConteudoXmlRet(rs.getString("DADOSNFERET"));

                        lista.add(entity);
                    }  
                } 
            }
            
            lista.sort(Comparator.comparing(XmlEntity::getNumeracao));
            
            return lista;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return null;
    }
    
    List<XmlEntity>buscarNotasPorSequencias(List<Integer> sequencias) {
        
        List<XmlEntity> lista = new ArrayList<>();
            
        int tamanhoLote = 2000;
        
        for (int i = 0; i < sequencias.size(); i += tamanhoLote) {
            
            List<Integer> loteAtual = sequencias.subList(i, Math.min(i + tamanhoLote, sequencias.size()));
            
            String placeholders = loteAtual.stream()
                    .map(n -> "?")
                    .collect(Collectors.joining(","));
            
            String sql = "SELECT B_NFE AS NUMERACAO, "
                    + "B_HORAS AS CHAVE, "
                    + "B_DEST AS DESTINATARIO, "
                    + "B_VALOR AS VALOR, "
                    + "B_DATAEMIS AS DATAEMISSAO, "
                    + "B_FORMA AS TIPO, "
                    + "B_DADOSNFE AS DADOSNFE, "
                    + "B_DADOSNFE_RET AS DADOSNFERET "
                    + "FROM TB_NFES "
                    + "WHERE B_NFE IN (" + placeholders + ") "
                    + "ORDER BY NUMERACAO";
            
            try (Connection conn = Conexao.conectar()){
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                for (int j = 0; j < loteAtual.size(); j++) {
                    stmt.setString(j + 1, loteAtual.get(j).toString());
                }

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        XmlEntity entity = new XmlEntity();
                        
                        entity.setNumeracao(rs.getInt("NUMERACAO"));
                        entity.setChave(rs.getString("CHAVE"));
                        entity.setDestinatario(rs.getString("DESTINATARIO"));
                        
                        NumberFormat formatoReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
                        double valor = Double.parseDouble(rs.getString("VALOR"));
                        entity.setValor(formatoReal.format(valor));
                        
                        entity.setDataEmissao(rs.getString("DATAEMISSAO"));
                        entity.setTipo(rs.getString("TIPO"));
                        entity.setConteudoXml(rs.getString("DADOSNFE"));
                        entity.setConteudoXmlRet(rs.getString("DADOSNFERET"));

                        lista.add(entity);
                    }  
                } 
            }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        lista.sort(Comparator.comparing(XmlEntity::getNumeracao));
        
        return lista;
    }
    
    List<XmlEntity>buscarNotasPorPeriodoESequencias(List<Integer> sequencias, String periodoInicial, String periodoFinal) {
        
        List<XmlEntity> lista = new ArrayList<>();
        
        int tamanhoLote = 2000;
        
        for (int i = 0; i < sequencias.size(); i += tamanhoLote) {
            
            List<Integer> loteAtual = sequencias.subList(i, Math.min(i + tamanhoLote, sequencias.size()));
            
            String placeholders = loteAtual.stream()
                    .map(n -> "?")
                    .collect(Collectors.joining(","));
            
            String sql = "SELECT B_NFE AS NUMERACAO, "
                    + "B_HORAS AS CHAVE, "
                    + "B_DEST AS DESTINATARIO, "
                    + "B_VALOR AS VALOR, "
                    + "B_DATAEMIS AS DATAEMISSAO, "
                    + "B_FORMA AS TIPO, "
                    + "B_DADOSNFE AS DADOSNFE, "
                    + "B_DADOSNFE_RET AS DADOSNFERET "
                    + "FROM TB_NFES "
                    + "WHERE convert(DATE, b_dataemis, 103) BETWEEN ? AND ? "
                    + "AND B_NFE IN (" + placeholders + ")"
                    + "ORDER BY convert(DATE, b_dataemis, 103), NUMERACAO";
            
            try (Connection conn = Conexao.conectar()){
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setString(1, periodoInicial);
                    stmt.setString(2, periodoFinal);
                    int seq = 2;
                    for (int j = 0; j < loteAtual.size(); j++) {
                        stmt.setString(seq + 1, loteAtual.get(j).toString());
                        seq++;
                    }

                    try (ResultSet rs = stmt.executeQuery()) {
                        while (rs.next()) {
                            XmlEntity entity = new XmlEntity();

                            entity.setNumeracao(rs.getInt("NUMERACAO"));
                            entity.setChave(rs.getString("CHAVE"));
                            entity.setDestinatario(rs.getString("DESTINATARIO"));

                            NumberFormat formatoReal = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
                            double valor = Double.parseDouble(rs.getString("VALOR"));
                            entity.setValor(formatoReal.format(valor));

                            entity.setDataEmissao(rs.getString("DATAEMISSAO"));
                            entity.setTipo(rs.getString("TIPO"));
                            entity.setConteudoXml(rs.getString("DADOSNFE"));
                            entity.setConteudoXmlRet(rs.getString("DADOSNFERET"));

                            lista.add(entity);
                        }  
                    } 
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        lista.sort(Comparator.comparing(XmlEntity::getNumeracao));
        
        return lista;
    }
    
    public int consultarUltimaNota() {
        
        int numeracao = 0;
        
        String sql = "SELECT TOP 1 B_NFE FROM TB_NFES ORDER BY convert(int, B_NFE) DESC";
        
        try (Connection conn = Conexao.conectar()){
        
            try (PreparedStatement stmtNome = conn.prepareStatement(sql)){
                ResultSet rsNome = stmtNome.executeQuery();

                if (rsNome.next()){
                    numeracao = rsNome.getInt("B_NFE");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return numeracao;
    }
}
