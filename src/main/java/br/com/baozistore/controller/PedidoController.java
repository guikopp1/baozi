package br.com.baozistore.controller;

import br.com.baozistore.model.Cliente;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.model.PedidoRequest;
import br.com.baozistore.model.Produto;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody PedidoRequest req) {
        if (req.quantidade() == null || req.quantidade() <= 0) {
            return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
        }
        Optional<Cliente> cliente = req.clienteId() == null ? Optional.empty() : clienteRepository.findById(req.clienteId());
        if (cliente.isEmpty()) {
            return ResponseEntity.badRequest().body("Cliente não encontrado.");
        }
        Optional<Produto> produto = req.produtoId() == null ? Optional.empty() : produtoRepository.findById(req.produtoId());
        if (produto.isEmpty()) {
            return ResponseEntity.badRequest().body("Produto não encontrado.");
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente.get());
        pedido.setProduto(produto.get());
        pedido.setQuantidade(req.quantidade());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoRepository.save(pedido));
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody PedidoRequest req) {
        Optional<Pedido> existente = pedidoRepository.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pedido pedido = existente.get();
        if (req.clienteId() != null) {
            Optional<Cliente> cliente = clienteRepository.findById(req.clienteId());
            if (cliente.isEmpty()) {
                return ResponseEntity.badRequest().body("Cliente não encontrado.");
            }
            pedido.setCliente(cliente.get());
        }
        if (req.produtoId() != null) {
            Optional<Produto> produto = produtoRepository.findById(req.produtoId());
            if (produto.isEmpty()) {
                return ResponseEntity.badRequest().body("Produto não encontrado.");
            }
            pedido.setProduto(produto.get());
        }
        if (req.quantidade() != null) {
            if (req.quantidade() <= 0) {
                return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
            }
            pedido.setQuantidade(req.quantidade());
        }
        return ResponseEntity.ok(pedidoRepository.save(pedido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
