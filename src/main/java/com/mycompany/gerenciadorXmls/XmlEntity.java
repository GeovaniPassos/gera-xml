/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciadorXmls;

/**
 *
 * @author SUPORTE 03
 */
public class XmlEntity {
    
    private String empresa;
    private int serieNfe;
    private int serieNfce;
    private int numeracao;
    private String chave;
    private String destinatario;
    private String valor;
    private String dataEmissao;
    private String tipo;
    private String conteudoXml;
    private String conteudoXmlRet;

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    public int getSerieNfe() {
        return serieNfe;
    }

    public void setSerieNfe(int serieNfe) {
        this.serieNfe = serieNfe;
    }
    
    public int getSerieNfce() {
        return serieNfce;
    }

    public void setSerieNfce(int serieNfce) {
        this.serieNfce = serieNfce;
    }

    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
    
    
    
    public String getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(String dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getConteudoXml() {
        return conteudoXml;
    }

    public void setConteudoXml(String conteudoXml) {
        this.conteudoXml = conteudoXml;
    }

    public int getNumeracao() {
        return numeracao;
    }

    public void setNumeracao(int numeracao) {
        this.numeracao = numeracao;
    }

    public String getConteudoXmlRet() {
        return conteudoXmlRet;
    }

    public void setConteudoXmlRet(String conteudoXmlRet) {
        this.conteudoXmlRet = conteudoXmlRet;
    }

    @Override
    public String toString() {
        return "XmlEntity{" + "empresa=" + empresa + ", serieNfe=" + serieNfe + ", serieNfce=" + serieNfce + ", numeracao=" + numeracao + ", chave=" + chave + ", destinatario=" + destinatario + ", valor=" + valor + ", dataEmissao=" + dataEmissao + ", tipo=" + tipo + ", conteudoXml=" + conteudoXml + ", conteudoXmlRet=" + conteudoXmlRet + '}';
    }
    
    
}
