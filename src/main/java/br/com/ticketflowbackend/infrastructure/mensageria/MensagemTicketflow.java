package br.com.ticketflowbackend.infrastructure.mensageria;

import java.time.Instant;

public class MensagemTicketflow {

    private String tipo;
    private String conteudo;
    private Instant criadoEm;

    public MensagemTicketflow() {
    }

    public MensagemTicketflow(String tipo, String conteudo, Instant criadoEm) {
        this.tipo = tipo;
        this.conteudo = conteudo;
        this.criadoEm = criadoEm;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public Instant getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(Instant criadoEm) {
        this.criadoEm = criadoEm;
    }
}
