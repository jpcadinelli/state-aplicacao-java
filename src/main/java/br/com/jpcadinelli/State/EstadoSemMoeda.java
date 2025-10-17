package br.com.jpcadinelli.State;

public class EstadoSemMoeda implements Estado {
    private final MaquinaDeVendas maquina;

    public EstadoSemMoeda(MaquinaDeVendas maquina) {
        this.maquina = maquina;
    }

    @Override
    public String inserirMoeda() {
        maquina.setEstado(maquina.getComMoeda());
        return "Moeda inserida.";
    }

    @Override
    public String selecionarProduto() {
        return "Insira uma moeda antes de selecionar o produto.";
    }

    @Override
    public String entregarProduto() {
        return "Nenhum produto selecionado.";
    }

    @Override
    public String reabastecer() {
        return "A máquina ainda possui estoque suficiente.";
    }
}
