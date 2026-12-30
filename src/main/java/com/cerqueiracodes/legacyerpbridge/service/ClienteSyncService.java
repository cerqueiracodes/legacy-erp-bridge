package com.cerqueiracodes.legacyerpbridge.service;

import com.cerqueiracodes.legacyerpbridge.model.Cliente;
import com.cerqueiracodes.legacyerpbridge.model.ClienteBoituva;
import com.cerqueiracodes.legacyerpbridge.repository.ClienteBoituvaRepository;
import com.cerqueiracodes.legacyerpbridge.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClienteSyncService {

    private final JdbcTemplate legacyJdbcTemplate;
    private final ClienteRepository clienteRepository;
    private final ClienteBoituvaRepository clienteBoituvaRepository;

    public ClienteSyncService(@Qualifier("legacyJdbcTemplate") JdbcTemplate legacyJdbcTemplate,
                              ClienteRepository clienteRepository,
                              ClienteBoituvaRepository clienteBoituvaRepository) {
        this.legacyJdbcTemplate = legacyJdbcTemplate;
        this.clienteRepository = clienteRepository;
        this.clienteBoituvaRepository = clienteBoituvaRepository;
    }

    public int sincronizarClientes() {
        int totalJd = sincronizarJd();
        int totalBoituva = sincronizarBoituva();
        return totalJd + totalBoituva;
    }

    private int sincronizarJd() {
        String sql = "SELECT id_cliente, regiao_id, nome_completo, endereco, numero, bairro, cidade, " +
                "ponto_referencia, telefone, data_spc, observacao, valor_devido, " +
                "data_ultimo_pagamento, valor_ultimo_pagamento FROM vw_ApiClientesJD";

        List<Cliente> clientes = legacyJdbcTemplate.query(sql, (rs, rowNum) -> {
            Cliente cliente = new Cliente();
            cliente.setIdCliente(rs.getInt("id_cliente"));
            cliente.setRegiaoId(rs.getInt("regiao_id"));
            cliente.setNomeCompleto(rs.getString("nome_completo"));
            cliente.setEndereco(rs.getString("endereco"));
            cliente.setNumero(rs.getString("numero"));
            cliente.setBairro(rs.getString("bairro"));
            cliente.setCidade(rs.getString("cidade"));
            cliente.setPontoReferencia(rs.getString("ponto_referencia"));
            cliente.setTelefone(rs.getString("telefone"));

            Timestamp tsSpc = rs.getTimestamp("data_spc");
            cliente.setDataSpc(tsSpc != null ? tsSpc.toLocalDateTime() : null);

            cliente.setObservacao(rs.getString("observacao"));
            cliente.setValorDevido(rs.getBigDecimal("valor_devido"));

            Timestamp tsUltPag = rs.getTimestamp("data_ultimo_pagamento");
            cliente.setDataUltimoPagamento(tsUltPag != null ? tsUltPag.toLocalDateTime() : null);
            cliente.setValorUltimoPagamento(rs.getBigDecimal("valor_ultimo_pagamento"));

            cliente.setDataAtualizacao(LocalDateTime.now());
            return cliente;
        });

        clienteRepository.saveAll(clientes);
        return clientes.size();
    }

    private int sincronizarBoituva() {
        String sql = "SELECT id_cliente, regiao_id, nome_completo, endereco, numero, bairro, cidade, " +
                "ponto_referencia, telefone, data_spc, observacao, valor_devido, " +
                "data_ultimo_pagamento, valor_ultimo_pagamento FROM vw_ApiClientesBoituva";

        List<ClienteBoituva> clientesBoituva = legacyJdbcTemplate.query(sql, (rs, rowNum) -> {
            ClienteBoituva cliente = new ClienteBoituva();
            cliente.setIdCliente(rs.getInt("id_cliente"));
            cliente.setRegiaoId(rs.getInt("regiao_id"));
            cliente.setNomeCompleto(rs.getString("nome_completo"));
            cliente.setEndereco(rs.getString("endereco"));
            cliente.setNumero(rs.getString("numero"));
            cliente.setBairro(rs.getString("bairro"));
            cliente.setCidade(rs.getString("cidade"));
            cliente.setPontoReferencia(rs.getString("ponto_referencia"));
            cliente.setTelefone(rs.getString("telefone"));

            Timestamp tsSpc = rs.getTimestamp("data_spc");
            cliente.setDataSpc(tsSpc != null ? tsSpc.toLocalDateTime() : null);

            cliente.setObservacao(rs.getString("observacao"));
            cliente.setValorDevido(rs.getBigDecimal("valor_devido"));

            Timestamp tsUltPag = rs.getTimestamp("data_ultimo_pagamento");
            cliente.setDataUltimoPagamento(tsUltPag != null ? tsUltPag.toLocalDateTime() : null);
            cliente.setValorUltimoPagamento(rs.getBigDecimal("valor_ultimo_pagamento"));

            cliente.setDataAtualizacao(LocalDateTime.now());
            return cliente;
        });

        clienteBoituvaRepository.saveAll(clientesBoituva);
        return clientesBoituva.size();
    }
}