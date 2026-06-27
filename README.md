# Comportamento por Dia da Semana

Projeto desenvolvido em Java para a disciplina de Projeto Orientado a Objetos da UNIFESP.

O objetivo é utilizar o padrão de projeto **Strategy** para definir um comportamento diferente para cada dia da semana. Também foi utilizado o **Null Object**, evitando tratamentos de `null` quando o usuário informa um dia inválido.

---

## Como executar

### Pré-requisitos

* JDK 17 ou superior
* VS Code com a extensão **Extension Pack for Java** (ou outra IDE compatível)

### Compilação

```bash
javac -encoding UTF-8 -d out src/*.java
```

### Execução

```bash
java -Dfile.encoding=UTF-8 -cp out Main
```

Também é possível executar diretamente pelo botão **Run** do VS Code.

---

## Estrutura do projeto

```
src/
├── Estrategia.java
├── SegundaFeira.java
├── TercaFeira.java
├── QuartaFeira.java
├── QuintaFeira.java
├── SextaFeira.java
├── Sabado.java
├── Domingo.java
├── EstrategiaNula.java
├── ContextoDiaSemana.java
└── Main.java
```

---

## Funcionamento

Ao iniciar o programa, o usuário pode escolher utilizar o dia atual do sistema ou informar um dia manualmente.

Cada dia possui uma estratégia própria, responsável por exibir uma mensagem diferente. Caso seja informado um dia inexistente, a estratégia nula é utilizada para tratar a situação sem interromper a execução do programa.

---

## Exemplo

```
Informe seu nome: Ana
Informe o dia da semana: quarta-feira
Informe uma tarefa: Finalizar relatório

Usuário: Ana
Dia consultado: quarta-feira
Prioridade: MÉDIA
Mensagem: Dia de revisão: verifique o andamento da atividade "Finalizar relatório".
```

Se for informado um dia inválido:

```
Informe o dia da semana: feriado

Usuário: Ana
Dia consultado: inválido ou não reconhecido
Prioridade: N/A
Mensagem: Nenhuma estratégia encontrada para o dia informado.
```

---

## Padrões utilizados

* **Strategy:** cada dia da semana possui uma implementação própria da interface `Estrategia`.
* **Null Object:** quando o dia informado não existe, é utilizada a classe `EstrategiaNula`, evitando verificações de `null` no restante do código.

---

## Autores

Clara Cavalheiro - 170263
Bruno Shiohei