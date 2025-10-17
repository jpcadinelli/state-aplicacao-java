package br.com.jpcadinelli.State;

public class EstadoComMoeda implements Estado {
    private final MaquinaDeVendas maquina;

    public EstadoComMoeda(MaquinaDeVendas maquina) {
        this.maquina = maquina;
    }

    @Override
    public String inserirMoeda() {
        return "Já existe uma moeda inserida.";
    }

    @Override
    public String selecionarProduto() {
        maquina.setEstado(maquina.getProdutoSelecionado());
        return "Produto selecionado.";
    }

    @Override
    public String entregarProduto() {
        return "Selecione um produto antes de solicitar a entrega.";
    }

    @Override
    public String reabastecer() {
        return "Não é necessário reabastecer agora.";
    }
}

