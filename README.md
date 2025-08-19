\# 📚 Projeto Autor – POO com Java



Este projeto foi desenvolvido como parte da disciplina de Programação Orientada a Objetos (POO) e tem como objetivo representar uma estrutura básica de uma biblioteca utilizando conceitos fundamentais da programação orientada a objetos em Java.



\## 🎯 Objetivo



Simular um sistema simples de gerenciamento de livros, autores e categorias, aplicando os pilares da POO: encapsulamento, abstração e associação entre objetos.



\## 🧱 Estrutura do Projeto



O projeto é composto por quatro classes principais:



\- `Autor`: representa o autor de um livro.

&nbsp; - Atributos: `nome`, `email`

&nbsp; 

\- `Categoria`: representa o gênero ou tipo do livro.

&nbsp; - Atributos: `nome`, `descricao`

&nbsp; 

\- `Livro`: representa o livro em si.

&nbsp; - Atributos: `titulo`, `autor`, `categoria`

&nbsp; - Método: `exibirInfoCompleta()` – exibe todas as informações do livro

&nbsp; 

\- `Teste`: classe principal que instancia objetos e demonstra o funcionamento do sistema.



\## 🔗 Relacionamento entre Classes



\- Cada `Livro` está associado a um `Autor` e a uma `Categoria`.

\- O método `exibirInfoCompleta()` do `Livro` imprime os dados do livro, do autor e da categoria.

\- A classe `Teste` serve como ponto de entrada para instanciar e testar os objetos.



\## 🖥️ Exemplo de Saída



Ao executar a classe `Teste`, o programa imprime as informações completas dos livros:



Título: Java para Iniciantes Autor: João Silva (joao@email.com) Categoria: Tecnologia - Livros sobre tecnologia e programação



Título: O Universo em Fantasia Autor: Maria Oliveira (maria@email.com) Categoria: Ficção - Livros de ficção científica e fantasia



Código



\## 🛠️ Tecnologias Utilizadas



\- Java 17+

\- IntelliJ IDEA

\- Git \& GitHub



\## ▶️ Como Executar



1\. Clone o repositório:

&nbsp;  ```bash

&nbsp;  git clone https://github.com/Jotab777/1808.git

Abra o projeto no IntelliJ IDEA.



Execute a classe Teste.java.



Veja a saída no console com as informações dos livros.



✍️ Autor

Projeto desenvolvido por João como parte da atividade acadêmica da FIAP.

