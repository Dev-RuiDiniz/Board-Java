# Board de Tarefas em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-37A162?style=for-the-badge&logo=mockito&logoColor=white)

Um projeto simples de console em Java que simula um board de tarefas, seguindo princípios de arquitetura de software em camadas para garantir modularidade, escalabilidade e facilidade de manutenção.

## 🚀 Funcionalidades

* **Adicionar Tarefa:** Crie novas tarefas com título e descrição.
* **Listar Tarefas:** Visualize todas as tarefas no board.
* **Atualizar Status:** Mude o status de uma tarefa para "A Fazer", "Em Andamento" ou "Concluído".
* **Atualizar Tarefa:** Modifique o título e a descrição de uma tarefa existente.
* **Remover Tarefa:** Exclua uma tarefa pelo seu ID.
* **Buscar por Status:** Filtre e visualize tarefas por seu status atual.
* **Tratamento de Erros:** A aplicação lida com entradas inválidas e tarefas não encontradas de forma robusta.

## 🧱 Arquitetura e Estrutura

O projeto foi construído seguindo uma arquitetura de software em camadas (ou N-Tier), que separa as responsabilidades do código, tornando-o mais limpo e fácil de testar.

A estrutura de pacotes é organizada da seguinte forma: