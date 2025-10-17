package br.com.jpcadinelli.State;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaquinaDeVendasTest {

    private MaquinaDeVendas maquina;

    @BeforeEach
    void setUp() {
        maquina = new MaquinaDeVendas(2);
    }

    @Test
    void deveInserirMoedaESelecionarProdutoComSucesso() {
        assertEquals("Moeda inserida.", maquina.inserirMoeda());
        assertEquals("Produto selecionado.", maquina.selecionarProduto());
    }

    @Test
    void deveEntregarProdutoEAbaixarEstoque() {
        maquina.inserirMoeda();
        maquina.selecionarProduto();

        String resultado = maquina.entregarProduto();

        assertTrue(resultado.contains("Produto entregue"));
        assertEquals(1, maquina.getEstoque());
    }

    @Test
    void deveFicarSemEstoqueDepoisDeDuasCompras() {
        maquina.inserirMoeda();
        maquina.selecionarProduto();
        maquina.entregarProduto();

        maquina.inserirMoeda();
        maquina.selecionarProduto();
        maquina.entregarProduto();

        String resultado = maquina.inserirMoeda();
        assertEquals("Máquina sem estoque. Moeda devolvida.", resultado);
        assertEquals(maquina.getSemEstoque().getClass(), maquina.getEstadoAtual().getClass());
    }

    @Test
    void naoPermiteSelecionarProdutoSemMoeda() {
        assertEquals("Insira uma moeda antes de selecionar o produto.", maquina.selecionarProduto());
    }

    @Test
    void naoPermiteEntregarSemProdutoSelecionado() {
        assertEquals("Nenhum produto selecionado.", maquina.entregarProduto());
    }

    @Test
    void naoPermiteInserirSegundaMoeda() {
        maquina.inserirMoeda();
        assertEquals("Já existe uma moeda inserida.", maquina.inserirMoeda());
    }

    @Test
    void deveReabastecerQuandoSemEstoque() {
        maquina.inserirMoeda();
        maquina.selecionarProduto();
        maquina.entregarProduto();

        maquina.inserirMoeda();
        maquina.selecionarProduto();
        maquina.entregarProduto();

        assertEquals(0, maquina.getEstoque());
        assertTrue(maquina.getEstadoAtual() instanceof EstadoSemEstoque);

        String retorno = maquina.reabastecer();

        assertTrue(retorno.contains("Máquina reabastecida"));
        assertEquals(5, maquina.getEstoque());
        assertTrue(maquina.getEstadoAtual() instanceof EstadoSemMoeda);
    }

    @Test
    void naoPermiteReabastecerDuranteVenda() {
        maquina.inserirMoeda();
        maquina.selecionarProduto();

        assertEquals("Não é permitido reabastecer durante a venda.", maquina.reabastecer());
    }
}
