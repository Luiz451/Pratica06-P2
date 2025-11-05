👨‍💻 Atividade Prática 16: Herança e Polimorfismo
Projeto desenvolvido para a disciplina Programação 2 da Universidade Federal Rural de Pernambuco (UFRPE).


Professor: Anderson Cavalcanti 


Aula: 16 - Prática 06 

🎯 Objetivo do Exercício
O objetivo desta atividade é aplicar os conceitos de Herança e Polimorfismo em Java para criar um sistema de gerenciamento de funcionários.

O sistema deve ser capaz de diferenciar Gerente e Atendente , ambos subclasses de Funcionario , e gerenciá-los em uma lista (ArrayList) através de um menu interativo de console.


📋 Requisitos da Atividade
O programa deve implementar as seguintes classes e funcionalidades:

Classes

Funcionario (Superclasse):

Atributos: nome, CPF, salario, dataNascimento.

Método: getSalario().


Gerente (Subclasse):

Deve ter o salário base acrescido de uma bonificação de R$ 2000,00.


Atendente (Subclasse):

Deve possuir um atributo adicional comissao.

Funcionalidades do Menu
O sistema deve utilizar um ArrayList para armazenar os funcionários e exibir um menu com as seguintes opções:

Adicionar gerente 

Adicionar atendente 

Listar todos os funcionários 

Mostrar salário de funcionário (busca por CPF) 

Sair (opção 0 no código) 

📂 Estrutura do Projeto
O código está organizado nas seguintes classes Java:

Funcionario.java: A superclasse base que define os atributos e métodos comuns a todos os funcionários.


Gerente.java: A subclasse que herda de Funcionario e aplica a bonificação de R$ 2000,00 diretamente em seu salário.


Atendente.java: A subclasse que herda de Funcionario.

EscritorioApp.java: A classe principal (main) que contém o menu interativo e gerencia a lista de funcionários, permitindo a interação do usuário via console.

🚀 Como Executar
Certifique-se de ter o Java JDK (qualquer versão recente) instalado em seu sistema.

Clone este repositório:

Bash

git clone [URL_DO_SEU_REPOSITÓRIO]
Navegue até o diretório dos arquivos .java (src).

Compile todas as classes:

Bash

javac *.java
Execute a classe principal EscritorioApp:

Bash

java EscritorioApp
O menu interativo será exibido no console.
