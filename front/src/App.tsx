import "./App.css";
import { useProdutoDados } from "./hooks/UseProduto.ts";
import { CartaoProduto } from "./componente/Card.tsx";

function App() {
    const { data, isLoading } = useProdutoDados();

    return (
        <>
            <header className="hero">
                <p className="hero-eyebrow">Gastronomia de excelência</p>
                <h1>Menu <em>Stream</em></h1>
                <p className="hero-sub">Uma curadoria de sabores cuidadosamente selecionados para sua experiência</p>
                <div className="divider">
                    <span className="divider-line" />
                    <span className="divider-icon">✦</span>
                    <span className="divider-line" />
                </div>
            </header>

            <main className="container">
                {isLoading ? (
                    <p className="estado">Carregando cardápio...</p>
                ) : (
                    <section className="grade-cartoes">
                        {data?.map((produto) => (
                            <CartaoProduto key={produto.id} produto={produto} />
                        ))}
                    </section>
                )}
            </main>
        </>
    );
}

export default App;
