package com.cerqueiracodes.legacyerpbridge.controller;

import com.cerqueiracodes.legacyerpbridge.model.Cliente;
import com.cerqueiracodes.legacyerpbridge.repository.ClienteRepository;
import com.cerqueiracodes.legacyerpbridge.service.ClienteSyncService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteSyncService syncService;
    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteSyncService syncService, ClienteRepository clienteRepository) {
        this.syncService = syncService;
        this.clienteRepository = clienteRepository;
    }

    @PostMapping("/sincronizar")
    public ResponseEntity<String> sincronizar() {
        int totalSincronizado = syncService.sincronizarClientes();
        return ResponseEntity.ok("Sincronização concluída! Total de clientes atualizados: " + totalSincronizado);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        return ResponseEntity.ok(clienteRepository.findAll());
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<Cliente>> buscarPorRegiao(@PathVariable Integer regiaoId) {
        return ResponseEntity.ok(clienteRepository.findByRegiaoId(regiaoId));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(clienteRepository.findByNomeCompletoContainingIgnoreCase(nome));
    }
}