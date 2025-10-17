package br.com.jpcadinelli.State;

public class EstadoSemEstoque implements Estado {
    private final MaquinaDeVendas maquina;

    public EstadoSemEstoque(MaquinaDeVendas maquina) {
        this.maquina = maquina;
    }

    @Override
    public String inserirMoeda() {
        return "Máquina sem estoque. Moeda devolvida.";
    }

    @Override
    public String selecionarProduto() {
        return "Máquina sem estoque. Não é possível selecionar produto.";
    }

    @Override
    public String entregarProduto() {
        return "Máquina sem estoque.";
    }

    @Override
    public String reabastecer() {
        return maquina.adicionarEstoque(5);
    }
}
