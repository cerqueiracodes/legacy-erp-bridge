package com.cerqueiracodes.legacyerpbridge.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "clientes_boituva")
public class ClienteBoituva {

    @Id
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "regiao_id", nullable = false)
    private Integer regiaoId;

    @Column(name = "nome_completo", nullable = false, length = 150)
    private String nomeCompleto;

    @Column(name = "endereco", length = 150)
    private String endereco;

    @Column(name = "numero", length = 30)
    private String numero;

    @Column(name = "bairro", length = 100)
    private String bairro;

    @Column(name = "cidade", length = 100)
    private String cidade;

    @Column(name = "ponto_referencia", length = 150)
    private String pontoReferencia;

    @Column(name = "telefone", length = 40)
    private String telefone;

    @Column(name = "data_spc")
    private LocalDateTime dataSpc;

    @Column(name = "observacao", length = 500)
    private String observacao;

    @Column(name = "valor_devido", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorDevido;

    @Column(name = "data_ultimo_pagamento")
    private LocalDateTime dataUltimoPagamento;

    @Column(name = "valor_ultimo_pagamento", precision = 10, scale = 2)
    private BigDecimal valorUltimoPagamento;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    public ClienteBoituva() {
    }

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public Integer getRegiaoId() { return regiaoId; }
    public void setRegiaoId(Integer regiaoId) { this.regiaoId = regiaoId; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getPontoReferencia() { return pontoReferencia; }
    public void setPontoReferencia(String pontoReferencia) { this.pontoReferencia = pontoReferencia; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public LocalDateTime getDataSpc() { return dataSpc; }
    public void setDataSpc(LocalDateTime dataSpc) { this.dataSpc = dataSpc; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public BigDecimal getValorDevido() { return valorDevido; }
    public void setValorDevido(BigDecimal valorDevido) { this.valorDevido = valorDevido; }

    public LocalDateTime getDataUltimoPagamento() { return dataUltimoPagamento; }
    public void setDataUltimoPagamento(LocalDateTime dataUltimoPagamento) { this.dataUltimoPagamento = dataUltimoPagamento; }

    public BigDecimal getValorUltimoPagamento() { return valorUltimoPagamento; }
    public void setValorUltimoPagamento(BigDecimal valorUltimoPagamento) { this.valorUltimoPagamento = valorUltimoPagamento; }

    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
