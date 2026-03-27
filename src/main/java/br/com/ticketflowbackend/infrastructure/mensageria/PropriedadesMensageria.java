package br.com.ticketflowbackend.infrastructure.mensageria;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mensageria")
public class PropriedadesMensageria {

    private String nomeExchange;
    private String nomeFila;
    private String chaveRoteamento;

    public String getNomeExchange() {
        return nomeExchange;
    }

    public void setNomeExchange(String nomeExchange) {
        this.nomeExchange = nomeExchange;
    }

    public String getNomeFila() {
        return nomeFila;
    }

    public void setNomeFila(String nomeFila) {
        this.nomeFila = nomeFila;
    }

    public String getChaveRoteamento() {
        return chaveRoteamento;
    }

    public void setChaveRoteamento(String chaveRoteamento) {
        this.chaveRoteamento = chaveRoteamento;
    }
}
