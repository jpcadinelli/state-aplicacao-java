# 🧩 Padrão de Projeto: State

## 📘 Visão Geral

O **padrão State** é um **padrão comportamental** que permite que um objeto altere seu comportamento quando seu estado interno muda.  
Externamente, ele aparenta mudar de classe, mas na prática, a variação ocorre por meio da **delegação do comportamento para objetos que representam cada estado**.

---

## 🎯 Intenção

> **Permitir que um objeto mude seu comportamento quando seu estado interno muda.**

Este padrão é útil quando um mesmo objeto deve reagir de maneiras diferentes a chamadas de métodos dependendo de uma condição interna (como “ligado/desligado”, “bloqueado/desbloqueado”, “em andamento/concluído”, etc.).

---

## 🧠 Motivação (Contexto Conceitual)

Imagine um objeto `Pedido` que pode estar em diferentes fases do ciclo de vida:
- `Novo`
- `Pago`
- `Enviado`
- `Entregue`

Cada fase (estado) exige **comportamentos distintos**:
- Apenas pedidos “Novos” podem ser pagos.
- Apenas pedidos “Pagos” podem ser enviados.
- Apenas pedidos “Enviados” podem ser marcados como entregues.

Ao invés de usar vários `if` ou `switch` espalhados no código, o padrão **State** encapsula esses comportamentos em **classes de estado independentes**.

---

## 🏗️ Estrutura

O padrão é composto por:

| Papel | Descrição |
|-------|------------|
| **Context** | O objeto que mantém a referência ao estado atual e delega o comportamento. |
| **State (Interface)** | Define os métodos que cada estado concreto deve implementar. |
| **ConcreteState** | Implementa o comportamento específico de um estado e pode alterar o estado do contexto. |

**Diagrama simplificado UML:**
```
┌────────────────────────┐
│        Context         │
│------------------------│
│ - estado: State        │
│ + setState(State)      │
│ + requisicao()         │
└──────────┬─────────────┘
           │ delega
           ▼
┌────────────────────────┐
│         State          │
│------------------------│
│ + requisicao()         │
└──────────┬─────────────┘
           │
 ┌─────────┴───────────────┐
 │                         │
▼                         ▼
ConcreteStateA         ConcreteStateB
```

---

## 💻 Exemplo Prático em Java

```java
// Interface que define o comportamento dos estados
interface Estado {
    void avancar(Pedido pedido);
    String getStatus();
}

// Contexto
class Pedido {
    private Estado estado;

    public Pedido() {
        this.estado = new Novo();
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void avancar() {
        estado.avancar(this);
    }

    public String getStatus() {
        return estado.getStatus();
    }
}

// Estados concretos
class Novo implements Estado {
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Pago());
    }

    public String getStatus() {
        return "Novo";
    }
}

class Pago implements Estado {
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Enviado());
    }

    public String getStatus() {
        return "Pago";
    }
}

class Enviado implements Estado {
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Entregue());
    }

    public String getStatus() {
        return "Enviado";
    }
}

class Entregue implements Estado {
    public void avancar(Pedido pedido) {
        System.out.println("Pedido já está entregue. Não pode mais avançar.");
    }

    public String getStatus() {
        return "Entregue";
    }
}

// Demonstração
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        System.out.println(pedido.getStatus()); // Novo

        pedido.avancar();
        System.out.println(pedido.getStatus()); // Pago

        pedido.avancar();
        System.out.println(pedido.getStatus()); // Enviado

        pedido.avancar();
        System.out.println(pedido.getStatus()); // Entregue

        pedido.avancar(); // Não avança mais
    }
}
```

---

## ⚙️ Vantagens

✅ Elimina condicionais complexas (`if` / `switch`) baseadas em estado.  
✅ Favorece a **cohesão**, isolando o comportamento por estado.  
✅ Facilita a **extensão** — novos estados podem ser adicionados sem alterar os existentes.  
✅ Favorece o **princípio aberto/fechado (OCP)**.

---

## ⚠️ Desvantagens

❌ Pode aumentar o número de classes no projeto.  
❌ Pode ser excessivo em sistemas simples com poucos estados.  
❌ A transição entre estados deve ser cuidadosamente projetada para evitar ciclos ou estados inválidos.

---

## 🧩 Aplicabilidade

Use o padrão **State** quando:
- O comportamento de um objeto depende de seu estado e deve mudar em tempo de execução.
- Existem **muitos condicionais** controlando o fluxo baseado em um atributo interno.
- Deseja **eliminar a lógica de controle** (if/else) e aplicar **polimorfismo** no lugar.

---

## 🧭 Comparações com Outros Padrões

| Padrão | Diferença principal |
|--------|----------------------|
| **Strategy** | Define diferentes **formas de executar uma tarefa**; o cliente escolhe a estratégia. |
| **State** | Define diferentes **estados de um mesmo objeto**, e o objeto muda de estado internamente. |

---

## 🧪 Teste de Unidade (Exemplo JUnit)

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveAvancarEntreEstadosCorretamente() {
        Pedido pedido = new Pedido();

        assertEquals("Novo", pedido.getStatus());
        pedido.avancar();
        assertEquals("Pago", pedido.getStatus());
        pedido.avancar();
        assertEquals("Enviado", pedido.getStatus());
        pedido.avancar();
        assertEquals("Entregue", pedido.getStatus());
    }
}
```

---

## 🧠 Dica de Estudo

> Experimente modelar um **sistema de autenticação de usuário**, onde o usuário pode estar nos estados:  
> `Não Logado`, `Logado`, `Bloqueado`.  
> Cada estado deve responder de maneira diferente às ações: *login*, *logout*, *bloquear*, *desbloquear*.

---

🧱 **Categoria:** Padrões Comportamentais