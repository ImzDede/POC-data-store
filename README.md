# Aplicação Android – Persistência de Dados com DataStore

## Descrição do Projeto

Este projeto consiste na evolução de uma aplicação Android previamente desenvolvida para consumo de um serviço REST. O foco desta etapa é a substituição do mecanismo de armazenamento local **SharedPreferences** pelo **DataStore**, conforme os conteúdos abordados na disciplina de Programação para Dispositivos Móveis.

A aplicação consome uma API pública para exibição de imagens de cães e permite ao usuário salvar imagens favoritas localmente, utilizando o DataStore como solução de persistência.

---

## Uso do DataStore

O **DataStore** é uma solução moderna de armazenamento de dados recomendada pelo Android, projetada para substituir o SharedPreferences. Nesta aplicação, foi utilizado o **Preferences DataStore**, adequado para o armazenamento de pares chave-valor.

O DataStore foi integrado ao projeto aproveitando a estrutura já existente, alterando apenas a forma de persistência dos dados favoritos, sem impactar o funcionamento geral da aplicação.

---

## Implementação do DataStore

A persistência das imagens favoritas é realizada através do DataStore, armazenando as URLs das imagens selecionadas pelo usuário.

As operações de leitura e escrita são feitas de forma **assíncrona**, utilizando **Kotlin Coroutines**, garantindo que não haja bloqueio da interface do usuário durante o acesso aos dados.

A substituição do SharedPreferences pelo DataStore envolveu:
- Criação da instância do DataStore;
- Implementação das funções de salvar e remover dados;
- Leitura reativa dos dados armazenados;
- Atualização automática da interface conforme as mudanças no DataStore.

---

## Vantagens do DataStore em Relação ao SharedPreferences

A adoção do DataStore trouxe melhorias significativas para o projeto:

- Operações assíncronas por padrão;
- Menor risco de corrupção de dados;
- Melhor desempenho em operações de leitura e escrita;
- Integração com Kotlin Coroutines e Flow;
- Solução oficialmente recomendada pelo Android para novos projetos.

Essas características tornam o DataStore mais seguro, moderno e adequado para aplicações Android atuais.

---

## Funcionalidade Aplicada

- Armazenamento de imagens favoritas utilizando DataStore;
- Remoção de imagens do armazenamento local;
- Atualização dinâmica da lista de favoritos;
- Reaproveitamento da lógica da aplicação REST já existente.

---

## Vídeo de Demonstração

O vídeo de demonstração apresenta:
- A adição de imagens aos favoritos;
- A persistência dos dados utilizando DataStore;
- A recuperação dos dados após o reinício da aplicação;
- A remoção de itens armazenados localmente.
