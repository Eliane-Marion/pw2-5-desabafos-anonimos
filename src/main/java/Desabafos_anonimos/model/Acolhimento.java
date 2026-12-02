
package Desabafos_anonimos.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "acolhimento")
public class Acolhimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String assunto;

    @Column(columnDefinition = "VARCHAR(MAX)")
    private String conteudo;

    @Column(name = "turma_origem")
    private String turmaOrigem;

    @Column(name = "grau_urgencia")
    private String grauUrgencia;

    private Boolean respondida = false;

    @Column(name = "data_envio")
    private LocalDate dataEnvio;

    public Acolhimento() {
    }


    public Long getId() {
        return id;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getTurmaOrigem() {
        return turmaOrigem;
    }

    public void setTurmaOrigem(String turmaOrigem) {
        this.turmaOrigem = turmaOrigem;
    }

    public String getGrauUrgencia() {
        return grauUrgencia;
    }

    public void setGrauUrgencia(String grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }

    public Boolean getRespondida() {
        return respondida;
    }

    public void setRespondida(Boolean respondida) {
        this.respondida = respondida;
    }

    public LocalDate getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(LocalDate dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

}
