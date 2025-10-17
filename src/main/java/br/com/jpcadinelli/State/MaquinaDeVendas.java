package br.com.jpcadinelli.State;

public class MaquinaDeVendas {
    private Estado estadoAtual;
    private int estoque;

    private final Estado semMoeda;
    private final Estado comMoeda;
    private final Estado produtoSelecionado;
    private final Estado semEstoque;

    public MaquinaDeVendas(int estoqueInicial) {
        this.semMoeda = new EstadoSemMoeda(this);
        this.comMoeda = new EstadoComMoeda(this);
        this.produtoSelecionado = new EstadoProdutoSelecionado(this);
        this.semEstoque = new EstadoSemEstoque(this);

        this.estoque = estoqueInicial;
        this.estadoAtual = estoqueInicial > 0 ? semMoeda : semEstoque;
    }

    public String inserirMoeda() {
        return estadoAtual.inserirMoeda();
    }

    public String selecionarProduto() {
        return estadoAtual.selecionarProduto();
    }

    public String entregarProduto() {
        return estadoAtual.entregarProduto();
    }

    public String reabastecer() {
        return estadoAtual.reabastecer();
    }

    void setEstado(Estado novoEstado) {
        this.estadoAtual = novoEstado;
    }

    Estado getSemMoeda() { return semMoeda; }
    Estado getComMoeda() { return comMoeda; }
    Estado getProdutoSelecionado() { return produtoSelecionado; }
    Estado getSemEstoque() { return semEstoque; }

    int getEstoque() { return estoque; }

    String liberarProduto() {
        if (estoque > 0) {
            estoque--;
            if (estoque == 0) {
                setEstado(semEstoque);
                return "Produto entregue. Estoque acabou!";
            }
            setEstado(semMoeda);
            return "Produto entregue com sucesso!";
        }
        setEstado(semEstoque);
        return "Sem estoque para liberar produto.";
    }

    String adicionarEstoque(int quantidade) {
        estoque += quantidade;
        setEstado(semMoeda);
        return "Máquina reabastecida com " + quantidade + " produtos. Total: " + estoque;
    }

    public Estado getEstadoAtual() {
        return estadoAtual;
    }
}
