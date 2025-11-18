package com.lanchesdatia.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    // Banco de dados em memória para Clientes
    private List<Cliente> clientesDb = new ArrayList<>();

    public ClienteController() {
        // Cliente de exemplo inicial
        Endereco end = new Endereco("Rua das Flores", "123", "Centro", "São Paulo");
        Cliente c1 = new Cliente(1L, "João da Silva", "joao@email.com", "11999999999", end, "123.456.789-00");
        c1.setPreferencias("Sem cebola");
        clientesDb.add(c1);
    }

    // 5.1 Listar todos os clientes (Apenas Ativos)
    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        List<Cliente> ativos = clientesDb.stream()
                .filter(Cliente::getAtivo)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ativos);
    }

    // 5.2 Buscar cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clientesDb.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
        return cliente.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 5.3 Buscar cliente por e-mail
    @GetMapping("/busca")
    public ResponseEntity<Cliente> buscarPorEmail(@RequestParam String email) {
        Optional<Cliente> cliente = clientesDb.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
        return cliente.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 5.4 Adicionar novo cliente
    @PostMapping
    public ResponseEntity<Cliente> adicionarCliente(@RequestBody Cliente novoCliente) {
        // Regra: Nome obrigatório e Endereço obrigatório
        if (novoCliente.getNomeCompleto() == null || novoCliente.getEndereco() == null) {
            return ResponseEntity.badRequest().build();
        }

        // Gera ID automático
        novoCliente.setId((long) (clientesDb.size() + 1));

        // Regras de inicialização
        novoCliente.setAtivo(true);
        novoCliente.setDataCadastro(LocalDate.now());
        novoCliente.setPedidos(""); // Inicia vazio
        novoCliente.setHistoricoCompras(""); // Inicia vazio

        clientesDb.add(novoCliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente);
    }

    // 5.5 Atualizar informações do cliente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @RequestBody Cliente dadosAtualizados) {
        Optional<Cliente> clienteOpt = clientesDb.stream().filter(c -> c.getId().equals(id)).findFirst();

        if (clienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Cliente cliente = clienteOpt.get();

        // Atualiza campos permitidos (Nome, Telefone, Endereço, Preferências)
        if (dadosAtualizados.getNomeCompleto() != null)
            cliente.setNomeCompleto(dadosAtualizados.getNomeCompleto());

        if (dadosAtualizados.getTelefone() != null)
            cliente.setTelefone(dadosAtualizados.getTelefone());

        if (dadosAtualizados.getPreferencias() != null)
            cliente.setPreferencias(dadosAtualizados.getPreferencias());

        // Atualiza Endereço (se enviado)
        if (dadosAtualizados.getEndereco() != null) {
            cliente.setEndereco(dadosAtualizados.getEndereco());
        }

       

        return ResponseEntity.ok(cliente);
    }
}