package br.com.jpcadinelli.State;

public class EstadoProdutoSelecionado implements Estado {
    private final MaquinaDeVendas maquina;

    public EstadoProdutoSelecionado(MaquinaDeVendas maquina) {
        this.maquina = maquina;
    }

    @Override
    public String inserirMoeda() {
        return "Aguarde, há uma compra em andamento.";
    }

    @Override
    public String selecionarProduto() {
        return "Produto já foi selecionado.";
    }

    @Override
    public String entregarProduto() {
        return maquina.liberarProduto();
    }

    @Override
    public String reabastecer() {
        return "Não é permitido reabastecer durante a venda.";
    }
}
