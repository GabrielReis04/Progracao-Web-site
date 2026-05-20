    package com.api.menustream.model;

    import jakarta.persistence.*;
    import lombok.Data;

    import java.time.LocalDateTime;
    import java.util.List;

    @Entity
    @Table(name = "pedidos")
    @Data
    public class Pedido {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private Long clienteId;

        @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
        @JoinColumn(name = "pedido_id")
        private List<ItemPedido> itensPedido;

        // Calculado automaticamente pelo serviço (itens * quantidade * 1.10)
        private Double valorTotal;

        @Column(nullable = false)
        private String status;

        private LocalDateTime dataPedido;

        private LocalDateTime dataEntrega;
    }
