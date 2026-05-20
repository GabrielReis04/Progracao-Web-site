import type { ProdutoDados } from "../interface/Produto.ts";
import "../componente/Card.css";

interface CartaoProdutoProps {
    produto: ProdutoDados;
}

export function CartaoProduto({ produto }: CartaoProdutoProps) {
    return (
        <div className="cartao">
            <div className="cartao-img-wrapper">
                <img src={produto.imagem} alt={produto.nome} />
                <div className="cartao-img-overlay" />
                <span className="cartao-categoria">{produto.categoria}</span>
            </div>

            <div className="cartao-conteudo">
                <h2>{produto.nome}</h2>
                <p className="cartao-descricao">{produto.descricao}</p>

                <div className="cartao-footer">
                    <span className="cartao-preco">
                        R$ {produto.preco.toFixed(2)}
                    </span>
                    <span className={`status ${produto.disponibilidade ? "disponivel" : "indisponivel"}`}>
                        {produto.disponibilidade ? "Disponível" : "Indisponível"}
                    </span>
                </div>
            </div>
        </div>
    );
}
