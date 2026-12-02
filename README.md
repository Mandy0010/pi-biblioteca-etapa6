# Sistema de Biblioteca - PI Etapa 6

Refatoração de um sistema desktop (Java Swing) para separar **regras de negócio** da **interface**,
aplicando princípios SOLID, deixando o núcleo pronto para ser reutilizado no sistema web (próxima etapa).

## Estrutura

| Pasta | Conteúdo |
|---|---|
| `desktop-legado/` | Versão desktop Swing original (tudo misturado em uma classe) - o "antes" |
| `biblioteca-core/` | Novo projeto NetBeans (Maven) com o núcleo refatorado - o "depois" |
| `docs/` | Documento de projeto, relatório da Etapa 6 e saída dos testes |

## Como executar (NetBeans)

1. `File > Open Project` e selecione `biblioteca-core` (e/ou `desktop-legado`).
2. Botão direito no projeto > **Run** (classe principal `com.biblioteca.Main`).
3. Os testes rodam no `main()` e mostram `[OK]`/`[FALHA]` no console.

Requisito: JDK 17 ou superior.

## Pacotes do núcleo

`model` · `politica` (Strategy/Decorator/Factory) · `repository` (interfaces + memória) · `service` · `exception`
