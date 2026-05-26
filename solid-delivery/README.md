# 🍕 SOLID Delivery — Princípios SOLID em Java

Implementação dos cinco princípios SOLID aplicados a um sistema de delivery em Java.

---

## 📁 Estrutura do Projeto

```
src/
├── srp/   → Single Responsibility Principle
├── ocp/   → Open/Closed Principle
├── lsp/   → Liskov Substitution Principle
├── isp/   → Interface Segregation Principle
└── dip/   → Dependency Inversion Principle
```

---

## 1️⃣ SRP — Single Responsibility Principle

> *"Uma classe deve ter apenas um motivo para mudar."*

**Problema resolvido:** separar as responsabilidades de um pedido em classes distintas.

| Classe | Responsabilidade única |
|---|---|
| `Pedido` | Armazenar os dados do pedido |
| `PedidoRepository` | Persistir/buscar pedidos |
| `PedidoPrinter` | Exibir informações do pedido |

**Como executar:**
```bash
javac src/srp/*.java -d out
java -cp out srp.MainSRP
```

---

## 2️⃣ OCP — Open/Closed Principle

> *"Aberto para extensão, fechado para modificação."*

**Problema resolvido:** adicionar novas formas de pagamento sem alterar código existente.

| Classe/Interface | Papel |
|---|---|
| `FormaPagamento` | Contrato (interface) para todos os pagamentos |
| `PagamentoCartao` | Implementação concreta — Cartão |
| `PagamentoPix` | Implementação concreta — PIX |
| `PagamentoDinheiro` | Implementação concreta — Dinheiro |
| `ProcessadorPagamento` | Orquestrador — nunca muda ao adicionar novos meios |

**Como executar:**
```bash
javac src/ocp/*.java -d out
java -cp out ocp.MainOCP
```

---

## 3️⃣ LSP — Liskov Substitution Principle

> *"Subclasses devem poder substituir suas superclasses sem quebrar o sistema."*

**Problema resolvido:** diferentes tipos de produtos usáveis de forma uniforme.

| Classe | Relação |
|---|---|
| `Produto` | Superclasse base |
| `Pizza` | Herda de Produto, estende `descricao()` |
| `Hamburguer` | Herda de Produto, estende `descricao()` |
| `Bebida` | Herda de Produto, estende `descricao()` |

O método `exibirCardapio(List<Produto>)` funciona com qualquer subclasse sem `instanceof`.

**Como executar:**
```bash
javac src/lsp/*.java -d out
java -cp out lsp.MainLSP
```

---

## 4️⃣ ISP — Interface Segregation Principle

> *"Uma classe não deve ser forçada a implementar interfaces que não usa."*

**Problema resolvido:** interfaces granulares e coesas por responsabilidade.

| Interface | Quem implementa |
|---|---|
| `Notificavel` | `ServicoPedidos` |
| `GerenciadorPedidos` | `ServicoPedidos` |
| `GerenciadorEntregas` | `ServicoEntregas` |
| `Relatorivel` | `ServicoEntregas` |

Nenhuma classe implementa métodos que não lhe pertencem.

**Como executar:**
```bash
javac src/isp/*.java -d out
java -cp out isp.MainISP
```

---

## 5️⃣ DIP — Dependency Inversion Principle

> *"Dependa de abstrações, não de implementações concretas."*

**Problema resolvido:** sistema de notificações desacoplado e facilmente substituível.

| Elemento | Papel |
|---|---|
| `ServicoNotificacao` | Abstração (interface) |
| `NotificacaoEmail` | Implementação concreta |
| `NotificacaoSMS` | Implementação concreta |
| `NotificacaoWhatsApp` | Implementação concreta |
| `GerenciadorPedidos` | Classe de alto nível — depende só da interface |

A dependência é injetada via **construtor** (Injeção de Dependência).

**Como executar:**
```bash
javac src/dip/*.java -d out
java -cp out dip.MainDIP
```

---

## ▶️ Compilar e executar tudo de uma vez

```bash
# Compilar todos os pacotes
javac src/**/*.java -d out

# Executar cada princípio
java -cp out srp.MainSRP
java -cp out ocp.MainOCP
java -cp out lsp.MainLSP
java -cp out isp.MainISP
java -cp out dip.MainDIP
```

---

## 📚 Resumo dos Princípios

| Sigla | Princípio | Ideia central |
|---|---|---|
| **S** | Single Responsibility | Uma classe = uma responsabilidade |
| **O** | Open/Closed | Extensível sem modificar código existente |
| **L** | Liskov Substitution | Subclasses substituem a superclasse sem problemas |
| **I** | Interface Segregation | Interfaces pequenas e específicas |
| **D** | Dependency Inversion | Dependa de abstrações, não de concretos |
