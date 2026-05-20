package com.api.menustream.service;

import com.api.menustream.model.ItemPedido;
import com.api.menustream.model.Pedido;
import com.api.menustream.model.Produto;
import com.api.menustream.repository.PedidoRepository;
import com.api.menustream.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * Calcula o valorTotal do pedido com base nos preços dos produtos * quantidade + 10% do garçom.
     * Fórmula: valorTotal = soma(precoProduto * quantidade) * 1.10
     */
    private double calcularValorTotal(List<ItemPedido> itens) {
        double subtotal = 0.0;

        for (ItemPedido item : itens) {
            Produto produto = produtoRepository.findById(item.getProdutoId())
                    .orElseThrow(() -> new RuntimeException(
                            "Produto não encontrado com id: " + item.getProdutoId()));

            subtotal += produto.getPreco() * item.getQuantidade();
        }

        // Acrescenta 10% do garçom
        double total = subtotal * 1.10;

        // Arredonda para 2 casas decimais
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public List<Pedido> buscarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    public List<Pedido> buscarPorStatus(String status) {
        return pedidoRepository.findByStatus(status);
    }

    public Pedido salvar(Pedido pedido) {
        // Calcula o valorTotal automaticamente, ignorando qualquer valor enviado
        double valorCalculado = calcularValorTotal(pedido.getItensPedido());
        pedido.setValorTotal(valorCalculado);
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizar(Long id, Pedido pedidoAtualizado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com id: " + id));

        pedido.setClienteId(pedidoAtualizado.getClienteId());
        pedido.setItensPedido(pedidoAtualizado.getItensPedido());
        pedido.setStatus(pedidoAtualizado.getStatus());
        pedido.setDataPedido(pedidoAtualizado.getDataPedido());
        pedido.setDataEntrega(pedidoAtualizado.getDataEntrega());

        // Recalcula o valorTotal com os novos itens
        double valorCalculado = calcularValorTotal(pedidoAtualizado.getItensPedido());
        pedido.setValorTotal(valorCalculado);

        return pedidoRepository.save(pedido);
    }

    public void deletar(Long id) {
        pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com id: " + id));
        pedidoRepository.deleteById(id);
    }
}
